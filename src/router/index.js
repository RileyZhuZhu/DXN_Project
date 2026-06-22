import Vue from "vue";
import Router from "vue-router";

Vue.use(Router);

/* Layout */
import Layout from "@/layout";

/* Router Modules */
/**
 * Note: sub-menu only appear when route children.length >= 1
 * Detail see: https://panjiachen.github.io/vue-element-admin-site/guide/essentials/router-and-nav.html
 *
 * hidden: true                   if set true, item will not show in the sidebar(default is false)
 * alwaysShow: true               if set true, will always show the root menu
 *                                if not set alwaysShow, when item has more than one children route,
 *                                it will becomes nested mode, otherwise not show the root menu
 * redirect: noRedirect           if set noRedirect will no redirect in the breadcrumb
 * name:'router-name'             the name is used by <keep-alive> (must set!!!)
 * meta : {
 roles: ['admin','editor']    control the page roles (you can set multiple roles)
 title: 'title'               the name show in sidebar and breadcrumb (recommend set)
 icon: 'svg-name'/'el-icon-x' the icon show in the sidebar
 noCache: true                if set true, the page will no be cached(default is false)
 affix: true                  if set true, the tag will affix in the tags-view
 breadcrumb: false            if set false, the item will hidden in breadcrumb(default is true)
 activeMenu: '/example/list'  if set path, the sidebar will highlight the path you set
 }
 */

/**
 * constantRoutes
 * a base page that does not have permission requirements
 * all roles can be accessed
 */


export const constantRoutes = [
  {
    path: "/redirect",
    component: Layout,
    hidden: true,
    children: [
      {
        path: "/redirect/:path(.*)",
        component: () => import("@/views/redirect/index")
      }
    ]
  },
  {
    path: "/login",
    component: () => import("@/views/login/index"),
    hidden: true
  },
  {
    path: "/auth-redirect",
    component: () => import("@/views/login/auth-redirect"),
    hidden: true
  },
  {
    path: "/404",
    component: () => import("@/views/error-page/404"),
    hidden: true
  },
  {
    path: "/401",
    component: () => import("@/views/error-page/401"),
    hidden: true
  },
  {
    path: "/",
    component: () => import("@/views/dashboard/index"),
    hidden: true,
    redirect: "/dashboard",
    children: [
      {
        path: "dashboard",
        component: () => import("@/views/dashboard/index"),
        name: "首页",
        meta: { title: "首页" }
        // roles: ['admin1', 'editor']
      }
    ]
  },
  {
    path: "/system",
    component: Layout,
    hidden: true,
    meta: {
      title: "系统设置",
      // icon: 'el-icon-menu',
      roles: ["admin1", "editor", "system"], // you can set roles in root nav
    },
    children: [
      {
        path: "userManagement",
        component: () => import("@/views/system/userManagement"),
        name: "用户管理",
        meta: { title: "用户管理" },
        // roles: ['admin1', 'editor']
      },
      {
        path: "databaseManagement",
        component: () => import("@/views/system/databaseManagement"),
        name: "数据库管理",
        meta: { title: "数据库管理" },
        // roles: ['admin1', 'editor']
      }
    ]
  },
];

/**
 * asyncRoutes
 * the routes that need to be dynamically loaded based on user roles
 */
/**
 * @description：{ 情报专题数据库路由 }
 * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date：{ 2025/12/16 }
 * @param：{ Null } 参数描述
 * @return：{ Null } 返回值描述
 */

export const asyncRoutes = [

  {
    path: "/overview",
    component: Layout,
    meta: {
      title: "总览",
      // icon: 'el-icon-menu',
      // roles: ["admin1", "editor", "base"], // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "index",
        component: () => import("@/views/overview/index"),
        name: "总览",
        meta: { title: "总览" },
        // roles: ['admin1', 'editor']
      }
    ]
  },
  {
    path: "/literature",
    component: Layout,
    meta: {
      title: "文献数据",
      // icon: 'el-icon-menu',
      roles: ["admin1", "editor", "literature"], // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "index",
        component: () => import("@/views/literature/index"),
        name: "文献数据",
        meta: { title: "文献数据" },
        // roles: ['admin1', 'editor']
      }
    ]
  },
  {
    path: "/patent",
    component: Layout,
    meta: {
      title: "专利数据",
      // icon: 'el-icon-menu',
      roles: ["admin1", "editor", "patent"], // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "index",
        component: () => import("@/views/patent/index"),
        name: "专利数据",
        meta: { title: "专利数据" },
        // roles: ['admin1', 'editor']
      }
    ]
  },

  {
    path: "/baseData",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "装备数据",
      // icon: 'el-icon-menu',
      roles: ["admin1", "editor", "base"] // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "entityModel",
        component: () => import("@/views/baseData/entityModel"),
        name: "装备数据",
        meta: { title: "装备数据" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/armyCompiled",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "编制数据",
      // icon: 'lock',
      roles: ["admin1", "editor", "army"] // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "index",
        component: () => import("@/views/armyCompiled/index"),
        name: "编制数据",
        meta: { title: "编制数据" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/deployData",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "部署数据",
      // icon: 'international',
      roles: ["admin1", "editor", "deploy"] // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "index",
        component: () => import("@/views/deployData/index"),
        name: "部署数据",
        meta: { title: "部署数据" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/directedEnergyProject",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "定向能项目研发",
      // icon: 'international',
      roles: ["admin1", "editor", "directedEnergy"] // you can set roles in root nav
    },
    routeType: "databaseManagement",
    children: [
      {
        path: "index",
        component: () => import("@/views/directedEnergyProject/index"),
        name: "定向能项目研发",
        meta: { title: "定向能项目研发" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/techPointAnalysis",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "技术点分析展示",
      // icon: 'international',
      roles: ["admin1", "editor", "techPointAnalysis"] // you can set roles in root nav
    },
    routeType: "techAssessment",
    children: [
      {
        path: "index",
        component: () => import("@/views/techPointAnalysis/index"),
        name: "技术点分析展示",
        meta: { title: "技术点分析展示" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/techPointCalculate",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "技术分析计算",
      // icon: 'international',
      roles: ["admin1", "editor", "techPointCalculate"] // you can set roles in root nav
    },
    routeType: "techAssessment",
    children: [
      {
        path: "index",
        component: () => import("@/views/techPointCalculate/index"),
        name: "技术分析计算",
        meta: { title: "技术分析计算" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/adaptAnalysis",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "技术与作战适配分析",
      // icon: 'international',
      roles: ["admin1", "editor", "adaptAnalysis"] // you can set roles in root nav
    },
    routeType: "techAssessment",
    children: [
      {
        path: "index",
        component: () => import("@/views/adaptAnalysis/index.vue"),
        name: "技术与作战适配分析",
        meta: { title: "技术与作战适配分析" }
        // hidden:true,
      },
      {
        path: "detail",
        component: () => import("@/views/adaptAnalysis/detail.vue"),
        name: "技术与作战适配分析详情",
        meta: { title: "技术与作战适配分析详情" },
        hidden: true,
      },
    ]
  },
  {
    path: "/compareEvaluation",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "技术对比评估",
      // icon: 'international',
      roles: ["admin1", "editor", "compareEvaluation"] // you can set roles in root nav
    },
    routeType: "techAssessment",
    children: [
      {
        path: "index",
        component: () => import("@/views/compareEvaluation/index"),
        name: "技术对比评估",
        meta: { title: "技术对比评估" }
        // hidden:true,
      }
    ]
  },
  {
    path: "/systemExperimentManagement",
    component: Layout,
    // alwaysShow: true, // will always show the root menu
    meta: {
      title: "大样本蒙特卡洛仿真",
      // icon: 'international',
      // roles: ["admin1", "editor", "systemExperimentManagement"] // you can set roles in root nav
    },
    routeType: "techAssessment",
    children: [
      {
        path: "index",
        component: () => import("@/views/systemExperimentManagement/index"),
        name: "大样本蒙特卡洛仿真",
        meta: { title: "大样本蒙特卡洛仿真" }
        // hidden:true,
      }
    ]
  },
  /** when your routing map is too long, you can split it into small modules **/
  // 404 page must be placed at the end !!!
  { path: "*", redirect: "/404", hidden: true }
];

const createRouter = () => new Router({
  mode: "history", // require service support
  scrollBehavior: () => ({ y: 0 }),
  routes: constantRoutes
});

const router = createRouter();

// Detail see: https://github.com/vuejs/vue-router/issues/1234#issuecomment-357941465
export function resetRouter() {
  const newRouter = createRouter();
  router.matcher = newRouter.matcher; // reset router
}

export default router;

