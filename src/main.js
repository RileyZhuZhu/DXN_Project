import Vue from 'vue'

import Cookies from 'js-cookie'

import 'normalize.css/normalize.css' // a modern alternative to CSS resets

import Element from 'element-ui'

Element.Dialog.props.closeOnClickModal.default = false  //全局修改默认配置，点击空白处不能关闭弹窗
Element.Dialog.props.closeOnPressEscape.default = false  //全局修改默认配置，按下ESC不能关闭弹窗

import './styles/element-variables.scss'
import enLang from 'element-ui/lib/locale/lang/en'// 如果使用中文语言包请默认支持，无需额外引入，请删除该依赖

import '@/styles/index.scss' // global css

import App from './App'
import store from './store'
import router from './router'

import './icons' // icon
import './permission' // permission control
import './utils/error-log' // error log

import * as filters from './filters' // global filters

/**
 * If you don't want to use mock-server
 * you want to use MockJs for mock api
 * you can execute: mockXHR()
 *
 * Currently MockJs will be used in the production environment,
 * please remove it before going online ! ! !
 */
// if (process.env.NODE_ENV === 'production') {
//   const { mockXHR } = require('../mock')
//   mockXHR()
// }

import md5 from 'js-md5'

Vue.prototype.$md5 = md5

//富文本编辑器
import VueQuillEditor from 'vue-quill-editor'

// require styles
import 'quill/dist/quill.core.css'
import 'quill/dist/quill.snow.css'
import 'quill/dist/quill.bubble.css'

Vue.use(VueQuillEditor /* { default global options } */)

Vue.use(Element, {
  size: Cookies.get('size') || 'medium' // set element-ui default size
  // locale: enLang // 如果使用中文，无需设置，请删除
})

// register global utility filters
Object.keys(filters).forEach(key => {
  Vue.filter(key, filters[key])
})

Vue.prototype.timeFormatter = function (row, index, cellValue) {
  // 时间戳为10位需*1000，时间戳为13位的话不需乘1000
  var date = new Date(cellValue)
  let y = date.getFullYear()
  let MM = date.getMonth() + 1
  MM = MM < 10 ? ('0' + MM) : MM
  let d = date.getDate()
  d = d < 10 ? ('0' + d) : d
  let h = date.getHours()
  h = h < 10 ? ('0' + h) : h
  let m = date.getMinutes()
  m = m < 10 ? ('0' + m) : m
  let s = date.getSeconds()
  s = s < 10 ? ('0' + s) : s
  return y + '-' + MM + '-' + d + ' ' + h + ':' + m + ':' + s
}
// 全局过滤器，转换boolean值
Vue.filter('booleanFilter', function (value, valueType) {
  let returnValue = value
  if (valueType && valueType === 'datetime') {
    // 对日期进行特殊处理，后台返回的是时间戳
    var date = new Date(value)
    let y = date.getFullYear()
    let MM = date.getMonth() + 1
    MM = MM < 10 ? ('0' + MM) : MM
    let d = date.getDate()
    d = d < 10 ? ('0' + d) : d
    let h = date.getHours()
    h = h < 10 ? ('0' + h) : h
    let m = date.getMinutes()
    m = m < 10 ? ('0' + m) : m
    let s = date.getSeconds()
    s = s < 10 ? ('0' + s) : s
    returnValue = y + '-' + MM + '-' + d + ' ' + h + ':' + m + ':' + s
  } else {
    if (value === true) {
      returnValue = '是'
    } else if (value === false) {
      returnValue = '否'
    } else if (value === 'null' || value === null) {
      returnValue = ''
    }
  }
  return returnValue
})
// 2020822 邓康欣 全局函数，值的设置——boolean值转中文，null转空
Vue.prototype.valueFormatter = function (row, column, cellValue, index) {
  if (cellValue === true || cellValue === 'true') {
    return '是'
  } else if (cellValue === false || cellValue === 'false') {
    return '否'
  } else if (cellValue === 'null' || cellValue === null) {
    return ''
  } else {
    return cellValue
  }
}

// 20200914 邓康欣 全局函数，禁用全选功能
Vue.prototype.disableSelectionAll = function (row) {
  if (row.columnIndex === 0) {
    return 'disableSelectionAll'
  }
}

Vue.config.productionTip = false

// window.addEventListener('storage',(e)=>{
//   localStorage.clear();
//    window.location.replace("/login?redirect=${this.$route.fullPath}")
// })

//禁止修改localStorage 值
window.addEventListener('storage', (e) => {
  localStorage.setItem(e.key, e.oldValue)
})

Vue.directive('drag', {
  bind: function (el) {
  },
  inserted: function (el) {
    let odiv = el
    let firstTime = ''
    let lastTime = ''
    el.onmousedown = function (e) {
      var disx = e.pageX - el.offsetLeft
      var disy = e.pageY - el.offsetTop

      odiv.setAttribute('ele-flag', false)
      odiv.setAttribute('draging-flag', true)
      firstTime = new Date().getTime()
      document.onmousemove = function (e) {
        el.style.left = e.pageX - disx + 'px'
        el.style.top = e.pageY - disy + 'px'
      }
      document.onmouseup = function (event) {
        document.onmousemove = document.onmouseup = null
        lastTime = new Date().getTime()
        if ((lastTime - firstTime) > 200) {
          odiv.setAttribute('ele-flag', true)
          event.stopPropagation()
        }
        setTimeout(function () {
          odiv.setAttribute('draging-flag', false)
        }, 100)

      }
    }

  }
})

new Vue({
  el: '#app',
  router,
  store,
  render: h => h(App)
})

Object.keys(filters).forEach(key => {
  Vue.filter(key, filters[key])
})
