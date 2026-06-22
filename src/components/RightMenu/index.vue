<template>
  <div class="right-menu">
    <div
      class="home-icon-container"
      v-if="!isHomePage"
    >
      <div
        class="right-menu-item1 hover-effect"
        @click="goToHomePage"
      >
        <div class="avatar-wrapper">
          <i class="el-icon-s-home"></i>
        </div>
      </div>
    </div>
    <div
      class="icon-container"
      v-if="isAdmin"
    >
      <el-dropdown
        class="right-menu-item1 hover-effect"
        trigger="click"
      >
        <div class="avatar-wrapper">
          <i class="el-icon-s-tools"></i>
        </div>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item
            @click.native="handleNavigatePage('userManagement')"
          >
            <span style="display:block;">用户管理</span>
          </el-dropdown-item>
          <el-dropdown-item @click.native="handleNavigatePage('databaseManagement')">
            <span style="display:block;">数据库管理</span>
          </el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>

    </div>
    <el-dropdown
      class="avatar-container right-menu-item hover-effect"
      trigger="click"
    >
      <div class="avatar-wrapper">
        <span style="margin-left:10px;vertical-align: top;font-weight: normal;">{{ user }}</span>
        <i class="el-icon-caret-bottom" />
      </div>
      <el-dropdown-menu slot="dropdown">
        <!-- <el-dropdown-item
          v-if="!isHomePage"
          @click.native="goToHomePage"
        >
          <span style="display:block;">返回首页</span>
        </el-dropdown-item> -->
        <el-dropdown-item @click.native="logout">
          <span style="display:block;">退出登录</span>
        </el-dropdown-item>
      </el-dropdown-menu>
    </el-dropdown>

  </div>
</template>

<script>
import { mapGetters } from "vuex";

export default {
  data() {
    return {
      user: "",
    };
  },
  created() {
    this.user = window.localStorage.getItem("username");
  },
  computed: {
    ...mapGetters([
      "sidebar",
      "avatar",
      "device"
    ]),
    // 2025/12/16, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 判断是否为首页
    isHomePage() {
      return this.$route.path === "/dashboard" || this.$route.path === "/";
    },
    // 判断当前用户是否为管理员
    isAdmin() {
      // 从localStorage获取用户角色，判断是否为管理员
      return window.localStorage.getItem('msgTime').slice(6, 7) === '1'
    }
  },
  methods: {
    async logout() {
      // this.$router.push(`/dashboard`)
      await this.$store.dispatch("user/logout");
      // this.$router.push(`/login?redirect=${ this.$route.fullPath }`)
      this.$router.push(`/login`);
    },
    /**
     * @description：{ 返回首页 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/16 }
     * @param：{ Null } 参数描述
     * @return：{ Null } 返回值描述
     */
    goToHomePage() {
      this.$router.push("/dashboard");
    },
    /**
     * @description：{ 用户管理和数据库页面跳转 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/16 }
     * @param：{ String } - 跳转地址
     * @return：{ Null }
     */
    handleNavigatePage(page) {
      this.$router.push(`/system/${ page }`);
    }
  }
};
</script>

<style
  lang="scss"
  scoped
>
.right-menu {
  float: right;
  height: 100%;
  line-height: 50px;

  .home-icon-container {
    float: left;
    margin-right: 10px;

    .right-menu-item1 {
      display: inline-block;
      height: 100%;
      font-size: 22px;
      color: #fff;
      vertical-align: text-bottom;

      &.hover-effect {
        cursor: pointer;
        transition: background .3s;

        &:hover {
          background: rgba(0, 0, 0, .025)
        }
      }
    }
  }

  .icon-container {
    float: left;

    .right-menu-item1 {
      display: inline-block;
      height: 100%;
      font-size: 22px;
      color: #fff;
      vertical-align: text-bottom;

      &.hover-effect {
        cursor: pointer;
        transition: background .3s;

        &:hover {
          background: rgba(0, 0, 0, .025)
        }
      }
    }
  }

  &:focus {
    outline: none;
  }

  .right-menu-item {
    display: inline-block;
    padding: 0 8px;
    height: 100%;
    font-size: 18px;
    color: #fff;
    vertical-align: text-bottom;

    &.hover-effect {
      cursor: pointer;
      transition: background .3s;

      &:hover {
        background: rgba(0, 0, 0, .025)
      }
    }
  }

  .avatar-container {
    margin-right: 30px;

    .avatar-wrapper {
      /*margin-top: 5px;*/
      position: relative;

      .user-avatar {
        cursor: pointer;
        width: 40px;
        height: 40px;
        border-radius: 10px;

      }

      .el-icon-caret-bottom {
        cursor: pointer;
        position: absolute;
        right: -20px;
        top: 20px;
        font-size: 12px;
      }
    }
  }
}
</style>
