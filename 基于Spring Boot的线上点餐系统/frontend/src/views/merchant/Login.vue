<template>
  <div class="merchant-login-container">
    <el-card class="login-card">
      <h2>商家登录</h2>
      <el-form :model="form" :rules="rules" ref="loginForm">
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="login" :loading="loading">登录</el-button>
          <el-button @click="register">注册</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'MerchantLogin',
  data() {
    return {
      form: {
        phone: '',
        password: ''
      },
      rules: {
        phone: [
          { required: true, message: '请输入手机号', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ]
      },
      loading: false
    }
  },
  methods: {
    async login() {
      this.$refs.loginForm.validate(async (valid) => {
        if (valid) {
          this.loading = true
          try {
            const res = await this.$http.post('/merchant/login', null, {
              params: this.form
            })
            this.$store.dispatch('login', {
              token: res.data.token,
              user: res.data.merchant,
              userType: 2
            })
            this.$message.success('登录成功')
            this.$router.push('/merchant/dashboard')
          } catch (error) {
            console.error(error)
          } finally {
            this.loading = false
          }
        }
      })
    },
    register() {
      this.$prompt('请输入店铺名称', '商家注册', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPattern: /.+/,
        inputErrorMessage: '店铺名称不能为空'
      }).then(async ({ value }) => {
        try {
          const res = await this.$http.post('/merchant/register', null, {
            params: {
              phone: this.form.phone,
              password: this.form.password,
              name: value
            }
          })
          this.$message.success('注册成功，请登录')
        } catch (error) {
          console.error(error)
        }
      })
    }
  }
}
</script>

<style scoped>
.merchant-login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: #f5f5f5;
}

.login-card {
  width: 400px;
  padding: 20px;
}

.login-card h2 {
  text-align: center;
  margin-bottom: 20px;
}
</style>
