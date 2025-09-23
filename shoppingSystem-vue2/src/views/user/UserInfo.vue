<template>
    <div class="user-info-container">
      <el-button class="back-btn" icon="el-icon-arrow-left" @click="goBack" type="text">返回</el-button>
      <div class="user-info-card">
        <div class="avatar-wrapper">
          <el-avatar :src="user.avatar" size="large" class="avatar"></el-avatar>
          <i class="el-icon-edit avatar-edit-icon" @click="openAvatarDialog"></i>
        </div>
        <div class="info-list">
          <div class="info-item">
            <span class="label">昵称：</span>{{ user.nickname }}
            <i class="el-icon-edit edit-icon" @click="openNicknameDialog"></i>
          </div>
          <div class="info-item">
            <span class="label">余额：</span>{{ user.balance }}
            <el-button type="primary" size="small">充值</el-button>
          </div>
          <div class="info-item">
            <span class="label">手机号：</span>
            <template v-if="user.phone">
              {{ user.phone }}
              <i class="el-icon-edit edit-icon" @click="openPhoneDialog"></i>
            </template>
            <el-button v-else type="primary" size="mini" @click="bindPhone">绑定手机号</el-button>
          </div>
          <div class="info-item">
            <span class="label">邮箱：</span>
            <template v-if="user.email">
              {{ user.email }}
              <i class="el-icon-edit edit-icon" @click="openEmailDialog"></i>
            </template>
            <el-button v-else type="primary" size="mini" @click="bindEmail">绑定邮箱</el-button>
          </div>
        </div>
        <el-button class="edit-btn" type="primary" @click="editInfo">保存</el-button>
      </div>
  
      <!-- 昵称编辑弹窗 -->
      <el-dialog title="修改昵称" :visible.sync="dialogVisible.nickname" width="30%">
        <el-input v-model="dialog.nickname" placeholder="请输入新的昵称"></el-input>
        <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible.nickname = false">取消</el-button>
          <el-button type="primary" @click="confirmNickname">确定</el-button>
        </span>
      </el-dialog>
  
      <!-- 头像上传弹窗 -->
      <el-dialog title="更换头像" :visible.sync="dialogVisible.avatar" width="30%">
        <el-upload
          class="avatar-uploader"
          :show-file-list="false"
          :http-request="() => {}"         
          :before-upload="beforeAvatarUpload">
          <img v-if="dialog.avatarPreview" :src="dialog.avatarPreview" class="avatar-preview" />
          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
        </el-upload>
        <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible.avatar = false">关闭</el-button>
          <el-button type="primary" @click="confirmAvatar">确定</el-button>
        </span>
      </el-dialog>
  
      <!-- 手机号编辑弹窗 -->
      <el-dialog title="修改手机号" :visible.sync="dialogVisible.phone" width="30%">
        <p>手机号修改功能待实现。</p>
        <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible.phone = false">关闭</el-button>
        </span>
      </el-dialog>
  
      <!-- 邮箱编辑弹窗 -->
      <el-dialog title="修改邮箱" :visible.sync="dialogVisible.email" width="30%">
        <p>邮箱修改功能待实现。</p>
        <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible.email = false">关闭</el-button>
        </span>
      </el-dialog>
    </div>
  </template>
  
  <script>
  import api from '@/api'; // 请根据你项目中的路径修改
  
  export default {
    name: 'UserInfo',
    data() {
      return {
        user: {
          nickname: '',
          avatar: '',
          balance: '',
          phone: '',
          email: ''
        },
        dialogVisible:{
            nickname: false,
            avatar: false,
            phone: false,
            email: false
        },
        dialog: {
          nickname: '',
          avatarPreview: '',
          avatar: '',
          phone: '',
          email: ''
        },
      };
    },
    created() {
      this.fetchUserInfo();
    },
    methods: {
      fetchUserInfo() {
        this.$api.getUserInfo().then(res => {
          if (res) {
            this.user = res.data;
            this.user.avatar = `http://localhost:8888/user/avatar/${res.data.avatar}`;
          }
        });
      },
      goBack() {
        this.$router.push('/index');
      },
      editInfo() {
        this.$message.info('修改功能待实现');
      },
      bindPhone() {
        this.$message.info('绑定手机号功能待实现');
      },
      bindEmail() {
        this.$message.info('绑定邮箱功能待实现');
      },
      openNicknameDialog() {
        this.dialog.nickname = this.user.nickname;
        this.dialogVisible.nickname = true;
      },
      openAvatarDialog() {
        this.dialog.avatar = this.user.avatar;
        this.dialog.avatarPreview=this.user.avatar;
        this.dialogVisible.avatar = true;
      },
      openPhoneDialog() {
        this.dialog.phone = this.user.phone;
        this.dialogVisible.phone = true;
      },
      openEmailDialog() {
        this.dialog.email = this.user.email;
        this.dialogVisible.email = true;
      },
      confirmNickname() {
        this.user.nickname = this.dialog.nickname;
        this.$api.userUpdateNickname({"nickname":this.dialog.nickname}).then(res=>{
          if(res.success){
            this.$message.success('修改昵称成功');
            this.dialogVisible.nickname = false;
          }else{
            this.$message.error('修改昵称失败');
          }
        })
      },
      async confirmAvatar() {
  if (!this.dialog.avatar) {
    this.$message.warning('请先选择头像图片');
    return;
  }

  const formData = new FormData();
  formData.append('avatar', this.dialog.avatar);

  try {
    const res = await this.$api.userUpdateAvatar(formData); // 手动调用上传接口
    if (res.success) {
      this.$message.success('头像修改成功');
      this.user.avatar = `http://localhost:8888/user/avatar/${res.data}`;
      this.dialogVisible.avatar = false;
      this.dialog.avatar = '';
      this.dialog.avatarPreview = '';
    } else {
      this.$message.error(res.data.msg);
    }
  } catch (error) {
    this.$message.error('头像上传失败');
  }
},
      beforeAvatarUpload(file) {
        const isImage = file.type.startsWith('image/');
        if (!isImage) {
          this.$message.error('只能上传图片类型');
          return false;
        }
        this.dialog.avatar = file;
        this.dialog.avatarPreview = URL.createObjectURL(file);
        return false;
      }
    },
  };
  </script>
  
  <style scoped>
  .user-info-container {
    max-width: 400px;
    margin: 40px auto;
    padding: 24px;
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
    position: relative;
  }
  .back-btn {
    position: absolute;
    left: 16px;
    top: 16px;
  }
  .user-info-card {
    display: flex;
    flex-direction: column;
    align-items: center;
  }
  .avatar-wrapper {
    position: relative;
  }
  .avatar {
    margin-bottom: 16px;
  }
  .avatar-edit-icon {
    position: absolute;
    bottom: 0;
    right: 0;
    background: #fff;
    border-radius: 50%;
    padding: 4px;
    font-size: 16px;
    color: #409EFF;
    cursor: pointer;
    box-shadow: 0 0 3px rgba(0, 0, 0, 0.2);
  }
  .info-list {
    width: 100%;
    margin-bottom: 24px;
    text-align: left;
  }
  .info-item {
    margin: 8px 0;
    font-size: 16px;
    display: flex;
    align-items: center;
  }
  .label {
    color: #888;
    min-width: 70px;
    display: inline-block;
  }
  .edit-icon {
    font-size: 16px;
    color: #409EFF;
    margin-left: 8px;
    cursor: pointer;
  }
  .edit-btn {
    width: 100%;
  }
  .avatar-uploader {
    display: block;
    text-align: center;
  }
  .avatar-uploader-icon {
    font-size: 28px;
    color: #999;
    line-height: 100px;
  }
  .avatar-preview {
    width: 100px;
    height: 100px;
    border-radius: 50%;
    object-fit: cover;
    margin: 0 auto;
  }
  </style>
  