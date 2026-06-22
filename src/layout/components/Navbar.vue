<template>
  <div class="navbar">
    <span class="system-title">{{ title }}</span>
    <div class="horizontal-menu">
      <div class="menu-container">
        <div
          v-for="route in permission_routes"
          :key="route.path"
          class="menu-item"
          :class="{ 'active': isActive(route) }"
          v-if="!route.hidden && route.meta && route.meta.title &&( !route.routeType || route.routeType === routeType)"
          @click="navigateToRoute(route)"
        >
          <!--          <i v-if="route.meta.icon" :class="route.meta.icon"></i>-->
          <span>{{ route.meta.title }}</span>
        </div>
      </div>
    </div>
    <RightMenu />
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import RightMenu from "@/components/RightMenu/index.vue";
import settings from "@/settings";

export default {
  components: {
    RightMenu
  },
  data() {
    return {
      user: '',
      routeType: ''
    }
  },
  created() {
    this.user = window.localStorage.getItem('username')
    this.routeType = window.localStorage.getItem('routeType')

    // 默认展示第一个菜单页面
    this.$nextTick(() => {
      const visibleRoutes = this.permission_routes.filter(route => !route.hidden && route.meta && route.meta.title)
      if (visibleRoutes.length > 0 && this.$route.path === '/') {
        this.navigateToRoute(visibleRoutes[0])
      }
    })
  },
  computed: {
    ...mapGetters([
      'sidebar',
      'avatar',
      'permission_routes'
    ]),
    title() {
      return settings.title
    }
  },
  methods: {
    /**
     * @description：{ 检查给定路由是否为当前激活路由 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/16 }
     * @param {Object} route - 要检查的路由对象
     * @returns {boolean} - 如果是激活路由返回true，否则返回false
     */
    isActive(route) {
      // 如果当前路由或要检查的路由不存在，返回false
      if (!this.$route || !route) return false
      // 获取当前路径
      const currentPath = this.$route.path

      // 检查当前路径是否以路由路径开头
      if (currentPath.startsWith(route.path)) {
        return true
      }

      // 检查重定向路径
      if (route.redirect && currentPath === route.redirect) {
        return true
      }

      // 检查子路由
      if (route.children && route.children.length > 0) {
        // 使用some方法检查是否有子路由匹配当前路径
        return route.children.some(child => {
          // 构建子路由的完整路径
          const childPath = `${ route.path }/${ child.path }`
          // 检查当前路径是否完全匹配或以子路由路径开头
          return currentPath === childPath || currentPath.startsWith(childPath)
        })
      }

      // 如果以上条件都不满足，返回false
      return false
    },

    /**
     * @description：{ 路由跳转 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/16 }
     * @param：{ Array} - 路由
     * @return：{ Null }
     */

    navigateToRoute(route) {
      if (!route) return

      // 检查是否有重定向路径
      if (route.redirect) {
        this.$router.push(route.redirect)
        return
      }

      // 如果有子路由，跳转到第一个子路由
      if (route.children && route.children.length > 0) {
        const firstChild = route.children[0]
        const childPath = `${ route.path }/${ firstChild.path }`
        this.$router.push(childPath)
        return
      }

      // 直接跳转到路由
      this.$router.push(route.path)
    },
  }
}
</script>

<style
  lang="scss"
  scoped
>
.navbar {
  height: 50px;
  overflow: hidden;
  position: relative;
  background: #003841;
  box-shadow: 0 1px 4px rgba(0, 21, 41, .08);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-left: 20px;

  .system-title {
    font-size: 24px;
    color: #fff;
  }

  .horizontal-menu {
    flex: 1;
    display: flex;
    justify-content: center;
    overflow: hidden;
    height: 50px;

    .menu-container {
      display: flex;
      white-space: nowrap;
      overflow-x: auto;
      scrollbar-width: none; /* Firefox */
      -ms-overflow-style: none; /* IE and Edge */

      &::-webkit-scrollbar {
        display: none; /* Chrome, Safari, Opera */
      }

      .menu-item {
        padding: 0 20px;
        height: 50px;
        line-height: 50px;
        color: #fff;
        cursor: pointer;
        border-bottom: 2px solid transparent;
        display: flex;
        align-items: center;
        font-size: 16px;

        i {
          margin-right: 5px;
        }

        &:hover {
          background-color: rgba(255, 255, 255, 0.1);
          color: #409EFF;
        }

        &.active {
          background-color: #006174;
          color: #FFFF00;
        }
      }
    }
  }
}
</style>
