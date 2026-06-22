<template>
  <div class="login-container">
    <div class="login-card">
      <div class="system-logo">
        <div class="logo-icon">
          <!-- 定向能武器主题图标 - 能量射线样式 -->
          <svg viewBox="0 0 24 24">
            <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.41 0-8-3.59-8-8s3.59-8 8-8 8 3.59 8 8-3.59 8-8 8z"/>
            <path d="M12 6v12l8-6z"/>
            <line x1="12" y1="6" x2="20" y2="12" stroke="#38bdf8" stroke-width="1.5"/>
            <line x1="12" y1="18" x2="20" y2="12" stroke="#38bdf8" stroke-width="1.5"/>
          </svg>
        </div>
      </div>
      <div class="system-title">
        <h1>{{ title }}</h1>
      </div>
      <el-form
        ref="loginForm"
        :model="loginForm"
        class="login-form"
        autocomplete="on"
        label-position="top"
      >
        <el-form-item prop="username">
          <el-input
            ref="username"
            v-model="loginForm.username"
            placeholder="用户名"
            name="username"
            type="text"
            tabindex="1"
            autocomplete="on"
          />
        </el-form-item>
        <el-tooltip
          v-model="capsTooltip"
          content="Caps lock is On"
          placement="right"
          manual
        >
          <el-form-item prop="password">
            <el-input
              :key="passwordType"
              ref="password"
              v-model="loginForm.password"
              :type="passwordType"
              placeholder="密码"
              name="password"
              tabindex="2"
              autocomplete="on"
              @keyup.native="checkCapslock"
              @blur="capsTooltip = false"
              @keyup.enter.native="handleLogin"
            />
          </el-form-item>
        </el-tooltip>
        <el-button
          :loading="loading"
          type="primary"
          style="width:100%;margin-bottom:30px;color:#fff;"
          @click.native.prevent="handleLogin"
        >登 录
        </el-button>
      </el-form>
      <div class="login_copyright">北京华戍防务技术有限公司 版权所有©2019-{{ times }}</div>
    </div>
  </div>
</template>

<script>
import { validUsername } from "@/utils/validate";
import { mapGetters } from "vuex";
import { getpermissions } from "@/api/user";
import settings from "@/settings";

export default {
  name: "Login",
  data() {
    const validateUsername = (rule, value, callback) => {
      if (!validUsername(value)) {
        callback(new Error("Please enter the correct user name"));
      } else {
        callback();
      }
    };
    const validatePassword = (rule, value, callback) => {
      // if (value.length < 6) {
      //   callback(new Error("The password can not be less than 6 digits"));
      // 20260411
      if (value.length < 6 || value.length > 20) {
        callback(new Error("密码长度必须在6-20位之间"));
      } else if (!/[a-zA-Z]/.test(value)) {
        callback(new Error("密码必须包含字母"));
      } else if (!/[0-9]/.test(value)) {
        callback(new Error("密码必须包含数字"));
      } else if (!/_/.test(value)) {
        callback(new Error("密码必须包含下划线"));
      } else {
        callback();
      }
    };
    return {
      loginForm: {
        username: "",
        password: ""
      },
      loginRules: {
        username: [{ required: true, trigger: "blur", validator: validateUsername }],
        password: [{ required: true, trigger: "blur", validator: validatePassword }]
      },
      passwordType: "password",
      capsTooltip: false,
      loading: false,
      showDialog: false,
      redirect: undefined,
      otherQuery: {},
      times: ""
    };
  },
  watch: {
    $route: {
      handler: function (route) {
        const query = route.query;
        if (query) {
          this.redirect = query.redirect;
          this.otherQuery = this.getOtherQuery(query);
        }
      },
      immediate: true
    }
  },
  created() {
    let data = new Date();
    this.times = data.getFullYear();
  },
  mounted() {
    if (this.loginForm.username === "") {
      this.$refs.username.focus();
    } else if (this.loginForm.password === "") {
      this.$refs.password.focus();
    }
  },
  computed: {
    ...mapGetters([
      "sidebar"
    ]),
    title() {
      return settings.title;
    }
  },
  methods: {
    checkCapslock(e) {
      const { key } = e;
      this.capsTooltip = key && key.length === 1 && (key >= "A" && key <= "Z");
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true;
          this.$store.dispatch("user/login", { ...this.loginForm, password: this.$md5(this.loginForm.password) })
            .then(() => {
              this.$router.push({ path: this.redirect || "/" });
              this.loading = false;
              this.$store.dispatch("app/toggleSideBar");  //第一次进入侧边栏隐藏
            })
            .catch((error) => {
              this.loading = false;
            });
        } else {
          return false;
        }
      });
    },
    getOtherQuery(query) {
      return Object.keys(query).reduce((acc, cur) => {
        if (cur !== "redirect") {
          acc[cur] = query[cur];
        }
        return acc;
      }, {});
    }
  }
};
</script>


<style scoped lang="scss">

.login-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #0a192f 0%, #112240 100%);
  background-attachment: fixed;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  position: relative;
  overflow: hidden;
}

/* 背景装饰元素 */
.login-container::before {
  content: "";
  position: absolute;
  width: 400px;
  height: 400px;
  background: radial-gradient(circle, rgba(66, 153, 225, 0.2) 0%, transparent 70%);
  border-radius: 50%;
  top: 10%;
  right: 15%;
  z-index: 0;
}

.login-container::after {
  content: "";
  position: absolute;
  width: 300px;
  height: 300px;
  background: radial-gradient(circle, rgba(139, 172, 205, 0.15) 0%, transparent 70%);
  border-radius: 50%;
  bottom: 10%;
  left: 15%;
  z-index: 0;
}

.login-card {
  background: rgba(15, 23, 42, 0.85);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);
  padding: 40px;
  width: 100%;
  max-width: 450px;
  position: relative;
  z-index: 1;
}

/* LOGO样式 */
.system-logo {
  text-align: center;
  margin-bottom: 20px;
}

.logo-icon {
  width: 80px;
  height: 80px;
  margin: 0 auto 15px;
  background: linear-gradient(135deg, rgba(56, 189, 248, 0.2) 0%, rgba(14, 165, 233, 0.1) 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid rgba(56, 189, 248, 0.2);
  position: relative;
}

.logo-icon::before {
  content: "";
  position: absolute;
  width: 40px;
  height: 40px;
  background: radial-gradient(circle, #38bdf8 0%, rgba(56, 189, 248, 0) 70%);
  border-radius: 50%;
  animation: pulse 2s infinite ease-in-out;
}

.logo-icon svg {
  width: 36px;
  height: 36px;
  fill: #38bdf8;
  z-index: 1;
}

/* 系统标题样式 */
.system-title {
  text-align: center;
  margin-bottom: 30px;
}

.system-title h1 {
  color: #e2e8f0;
  font-size: 22px;
  font-weight: 600;
  margin-bottom: 8px;
  letter-spacing: 0.5px;
}

.system-title p {
  color: #94a3b8;
  font-size: 14px;
}

/* 底部版权信息 */
.login_copyright {
  text-align: center;
  margin-top: 25px;
  color: #64748b;
  font-size: 12px;
}

::v-deep .el-input--medium .el-input__inner {
  height: 42px !important;
  line-height: 42px !important;
}

::v-deep .el-button--medium {
  padding: 13px 20px;
  font-weight: bold;
  font-size: 16px;
}


</style>
