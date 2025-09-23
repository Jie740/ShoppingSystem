<template>
    <div class="register-container">
      <el-card class="box-card">
        <div class="register-body">
          <div class="register-title">
            <span style="color: #111; font-size: 28px">商家注册</span>
          </div>
          <el-form ref="form" :model="registerForm" :rules="rules" @submit.native.prevent>
            <el-form-item prop="username">
              <el-input placeholder="请输入用户名" v-model="registerForm.username" class="register-input" clearable></el-input>
            </el-form-item>
            <el-form-item prop="password">
              <el-input placeholder="请输入密码" v-model="registerForm.password" class="register-input" show-password></el-input>
            </el-form-item>
            <el-form-item prop="shopName">
              <el-input placeholder="请输入店铺名" v-model="registerForm.shopName" class="register-input" clearable></el-input>
            </el-form-item>
            <el-form-item prop="phone">
              <el-input placeholder="请输入联系方式" v-model="registerForm.phone" class="register-input" clearable></el-input>
            </el-form-item>
            <div class="register-submit">
              <el-button @click="register" class="custom-button" size="small">注册</el-button>
              <el-button @click="toLogin" class="custom-button" size="small" style="margin-left: 20px">返回</el-button>
            </div>
          </el-form>
        </div>
      </el-card>
    </div>
  </template>
  
  <script>
  export default {
    name: 'Register',
    data() {
      return {
        registerForm: {
          username: '',
          password: '',
          shopName: '',
          phone: '',
        },
        rules: {
          username: [
            { required: true, message: '请输入商家名', trigger: 'blur' }
          ],
          password: [
            { required: true, message: '请输入密码', trigger: 'blur' },
          ],
          shopName: [
            { required: true, message: '请输入店铺名', trigger: 'blur' },
          ],
          phone: [
            { required: true, message: '请输入联系方式', trigger: 'blur' },
          ],
        }
      }
    },
    methods: {
        async register() {
  try {
    await this.$refs.form.validate();
    // 如果通过校验，发起请求
    const result = await this.$api.merchantRegister(this.registerForm);
    if (result.success) {
      this.$message.success('注册成功');
      this.toLogin();
    } else {
      this.$message.error(result.msg || '注册失败');
    }
  } catch (e) {
    // 判断是否是校验失败
    if (e && typeof e === 'object') {
      this.$message.error('请填写完整信息');
    } else {
      this.$message.error('注册失败，网络异常');
    }
  }
},
      toLogin() {
        this.$router.push('/login');
      },
    }
  }
  </script>
  
  <style scoped>
  .register-container {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    background: #f5f5f5;
  }
  .box-card {
    width: 400px;
    border-radius: 10px;
  }
  .register-body {
    padding: 30px;
  }
  .register-title {
    padding-bottom: 30px;
    text-align: center;
    font-weight: 600;
    font-size: 20px;
    color: #409eff;
  }
  .register-input {
    width: 100%;
  }
  .register-submit {
    display: flex;
    justify-content: flex-start;
    margin-top: 20px;
  }
  .el-button.custom-button {
    font-size: 12px;
    border-radius: 10px;
    border: 1px solid #ccc;
    color: #666;
  }
  </style>
  