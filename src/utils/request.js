import axios from 'axios'
import { MessageBox, Message, Loading } from 'element-ui'
import store from '@/store'
import { getToken } from '@/utils/auth'

// create an axios instance
const service = axios.create({
  baseURL: process.env.VUE_APP_BASE_API// url = base url + request url
  // withCredentials: true, // send cookies when cross-domain requests
  // timeout: 60000 // request timeout
})

let loadingInstance = null
let requestCount = 0

// 显示loading
function showLoading() {
  if (requestCount === 0) {
    loadingInstance = Loading.service({
      lock: true,
      text: '加载中...',
      background: 'rgba(0, 0, 0, 0.7)'
    })
  }
  requestCount++
}

// 隐藏loading
function hideLoading() {
  if (requestCount <= 0) return
  requestCount--
  if (requestCount === 0) {
    loadingInstance?.close()
  }
}
// request interceptor
service.interceptors.request.use(
  config => {
    // do something before request is sent
    // 如果配置需要显示loading，则显示loading（包括下载请求）
    if (config.showLoading === true) {
      showLoading()
    }

    if (store.getters.token) {
      // let each request carry token
      // ['X-Token'] is a custom headers key
      // please modify it according to the actual situation
      config.headers['Authorization'] = getToken()
    }
    return config
  },
  error => {
    // do something with request error
    console.log(error) // for debug
    hideLoading()
    return Promise.reject(error)
  }
)

// response interceptor
service.interceptors.response.use(
  /**
   * If you want to get http information such as headers or status
   * Please return  response => response
   */

  /**
   * Determine the request status by custom code
   * Here is just an example
   * You can also judge the status by HTTP Status Code
   */
  response => {
    // 隐藏loading
    hideLoading()

    // 如果是文件下载请求，直接返回response
    if (response.config.responseType === 'blob') {
      return response
    }

    const res = response.data
    if (res.code == 200) {
      return res
    } else {
      if (response.headers.requesttype === 'file') {
        return res
      }
      
      if (res.code == 401) {
        
        Message({
          message: '登录已过期，请重新登录',
          type: 'error'
        })
        // 清除token并跳转到登录页
        store.dispatch('user/resetToken').then(() => {
          location.reload()
        })
        return res
      } else if (res.code == 404) {
        return res
      } else if (res.code == 400) {
        return res
      } else if (res.code == 413) {
        Message({
          message: '数据库版本不匹配，请更新数据库！否则可能会发生未知错误，请立即更新',
          type: 'error'
        })
        return res
      } else if (res.code == 700) {
        Message({
          message: '授权已过期，请重新授权!',
          type: 'error'
        })
        return res
      } else if (res.code == 701) {
        MessageBox({
          // dangerouslyUseHTMLString:true,
          message: res.message,
          type: 'error'
        })
        return res
      } else if (res.code == 409) {
        MessageBox({
          // dangerouslyUseHTMLString:true,
          message: res.message,
          type: 'error'
        })
        return res
      } else {
        if (res.code == 402) {
          let errorMessage = ''
          if(res.message == 'Bad credentials'){
            errorMessage = '登录失败，请重新登录'
          }else{
            errorMessage = res.message
          }
          Message({
            // message: '登陆失败，用户名或密码错误',
            message: errorMessage,
            type: 'error'
          })
        } else {
          Message({
            message: res.message || 'Error',
            type: 'error'
          })
        }
        return
      }
    }
    // if the custom code is not 20000, it is judged as an error.
    // if (res.code !== 200) {
    // Message({
    //   message: res.message || 'Error',
    //   type: 'error',
    //   duration: 5 * 1000
    // })

    // // 50008: Illegal token; 50012: Other clients logged in; 50014: Token expired;
    // if (res.code === 50008 || res.code === 50012 || res.code === 50014) {
    //   // to re-login
    //   MessageBox.confirm('You have been logged out, you can cancel to stay on this page, or log in again', 'Confirm logout', {
    //     confirmButtonText: 'Re-Login',
    //     cancelButtonText: 'Cancel',
    //     type: 'warning'
    //   }).then(() => {
    //     store.dispatch('user/resetToken').then(() => {
    //       location.reload()
    //     })
    //   })
    // }
    // return Promise.reject(new Error(res.message || 'Error'))
    // } else {
    //   return res
    // }
  },
  error => {
    // 隐藏loading
    hideLoading()

    console.log('err' + error) // for debug
    // console.log(7773333,error,error.response.status,8888,error.response.code)
    // 处理401错误
    if (error.response && error.response.status === 401) {
      Message({
        message: '登录已过期，请重新登录',
        type: 'error'
      })
      // 清除token并跳转到登录页
      store.dispatch('user/resetToken').then(() => {
        location.reload()
      })
      return
    }
    
    Message({
      message: error.message,
      type: 'error',
      duration: 3000
    })
    return Promise.reject(error)
  }
)

export default service
