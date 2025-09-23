<template>
    <div class="login-container">
      <el-card class="box-card">
        <div class="login-body">
          <!-- 切换登录角色 -->
          <div class="role-toggle">
            <el-button
              :type="loginForm.role === 'user' ? 'primary' : 'default'"
              @click="switchRole('user')"
              class="role-btn"
            >用户登录</el-button>
            <el-button
              :type="loginForm.role === 'merchant' ? 'primary' : 'default'"
              @click="switchRole('merchant')"
              class="role-btn"
            >商家登录</el-button>
          </div>
  
          <!-- 登录标题 -->
          <div class="login-title">
            <span>{{ loginForm.role === 'user' ? '用户登录' : '商家登录' }}</span>
          </div>
  
          <!-- 登录表单 -->
          <el-form ref="form" :model="loginForm" :rules="rules" @submit.native.prevent>
            <el-form-item prop="username">
              <el-input placeholder="请输入账号" v-model="loginForm.username" class="login-input" />
            </el-form-item>
            <el-form-item prop="password">
              <el-input
                type="password"
                placeholder="请输入密码"
                v-model="loginForm.password"
                class="login-input"
                show-password
              />
            </el-form-item>
  
            <!-- 按钮操作 -->
            <div class="login-submit">
              <el-button @click="login" class="custom-button" size="small">登录</el-button>
              <el-button @click="toRegister" class="custom-button" size="small" style="margin-left: 20px">注册</el-button>
              <el-button @click="toIndex" class="custom-button" size="small" style="margin-left: 20px">返回主页</el-button>
            </div>
          </el-form>
        </div>
      </el-card>
    </div>
  </template>
  
  <script>
  export default {
    name: 'Login',
    data() {
      return {
        loginForm: {
          username: '',
          password: '',
          role: 'user' // 默认用户登录
        },
        rules: {
          // username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
          // password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
        }
      }
    },
    methods: {
      switchRole(role) {
        this.loginForm.role = role;
      },
      async login() {
        // try {
        //   await this.$refs.form.validate();
        //   const result = await this.$api.login(this.loginForm);
        //   const token = result.data.token;
        //   const role = result.data.role;
        //   if (token) {
        //     localStorage.setItem('token', token);
        //     localStorage.setItem('role', role);
        //     this.$message.success('登录成功');
            this.toIndex();
        //   } else {
        //     this.$message.error('用户名或密码错误');
        //   }
        // } catch (e) {
        //   if (e && typeof e === 'object') {
        //     this.$message.error('请填写完整信息');
        //   } else {
        //     this.$message.error('登录失败，网络异常');
        //   }
        // }
      },
      toRegister() {
        // 根据角色跳转注册页面
        if (this.loginForm.role === 'user') {
          this.$router.push('/user/register');
        } else {
          this.$router.push('/merchant/register');
        }
      },
      toIndex() {
        this.$router.push('/index');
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
  .role-toggle {
    display: flex;
    justify-content: center;
    margin-bottom: 20px;
  }
  .role-btn {
    margin: 0 10px;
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
  