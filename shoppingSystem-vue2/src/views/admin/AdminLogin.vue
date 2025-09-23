<template>
  <div class="login-container">
    <el-card class="box-card">
      <div class="login-body">
        <div class="login-title">
          <span style="color: #111; font-size: 28px">管理员登录</span>
        </div>
        <el-form ref="form" :model="adminForm" :rules="rules" @submit.native.prevent>
          <el-form-item prop="username">
            <el-input placeholder="请输入管理员账号" v-model="adminForm.username" class="login-input" clearable></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input placeholder="请输入管理员密码" v-model="adminForm.password" class="login-input" show-password></el-input>
          </el-form-item>
          <div class="login-submit">
            <el-button @click="login" class="custom-button" size="small">登录</el-button>
            <el-button @click="toUserLogin" class="custom-button" size="small" style="margin-left: 20px">返回前台</el-button>
          </div>
        </el-form>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'AdminLogin',
  data() {
    return {
      adminForm: {
        username: '',
        password: ''
      },
      rules: {
        username: [
          { required: true, message: '请输入管理员账号', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入管理员密码', trigger: 'blur' },
          { min: 6, max: 16, message: '长度在 6 到 16 个字符', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    async login() {
      try {
        await this.$refs.form.validate();
        // 管理员登录逻辑
        this.$message.success('登录成功（请补充实际逻辑）');
      } catch (e) {
        this.$message.error('请填写完整信息');
      }
    },
    toUserLogin() {
      this.$router.push('/user/login');
    }
  }
}
</script>

<style scoped>
.login-container {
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
.login-body {
  padding: 30px;
}
.login-title {
  padding-bottom: 30px;
  text-align: center;
  font-weight: 600;
  font-size: 20px;
  color: #409eff;
}
.login-input {
  width: 100%;
}
.login-submit {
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