import { login, logout, getInfo, getpermissions } from '@/api/user'
import { getToken, setToken, removeToken } from '@/utils/auth'
import { resetRouter } from '@/router'
import store from "@/store";

const state = {
  token: getToken(),
  name: '',
  avatar: '',
  introduction: '',
  roles: []

}
let usernames = ''
const mutations = {
  SET_TOKEN: (state, token) => {
    state.token = token
  },
  SET_INTRODUCTION: (state, introduction) => {
    state.introduction = introduction
  },
  SET_NAME: (state, name) => {
    state.name = name
  },
  SET_AVATAR: (state, avatar) => {
    state.avatar = avatar
  },
  SET_ROLES: (state, roles) => {
    state.roles = roles
  }

}

const actions = {
  // user login
  login({ commit }, userInfo) {
    const { username, password } = userInfo
    return new Promise((resolve, reject) => {
      login({ uname: username.trim(), pwd: password })
        .then((response) => {
          const { obj } = response
          commit('SET_TOKEN', obj.token)
          // console.log(obj.token);
          setToken(obj.token)
          usernames = obj.userDetail.account
          window.localStorage.setItem('username', obj.userDetail.userName)
          window.localStorage.setItem('account', obj.userDetail.account)
          let authType = obj.userDetail.type
          let isOpen = obj.userDetail.isOpen //是否是私有化 0普通  1数据私有化
          window.localStorage.setItem('msgTime', '123690' + authType + '136975')
          window.localStorage.setItem('setType', obj.userDetail.sign)
          window.localStorage.setItem('accountType', obj.userDetail.accountType)
          window.localStorage.setItem('msgTime1', '133670' + isOpen + '136075')
          let datas = {
            account: obj.userDetail.account
          }
          getpermissions(datas).then((res) => {
            let rowList = []
            if (res.code == '200' || res.code == '413') {
              if (window.localStorage.getItem('accountType') == 1) {
                window.localStorage.setItem('roleAuth', '其他') //指未来指挥官
                window.localStorage.setItem('baseMenuCode', 'base') //基础数据
                window.localStorage.setItem('baseAuthorType', '1')
                window.localStorage.setItem('armyMenuCode', 'army') //部队编制
                window.localStorage.setItem('armyAuthorType', '1')
                window.localStorage.setItem('deployMenuCode', 'deploy') //部署
                window.localStorage.setItem('deployAuthorType', '1')
                rowList = ['base', 'army', 'deploy']
                window.localStorage.setItem('roleList', rowList)
              }
              if (res.obj.data.roleName != '管理员' && res.obj.data.roleAuthorityDOList != null) {
                window.localStorage.setItem('roleAuth', '其他')
                for (let i = 0; i < res.obj.data.roleAuthorityDOList.length; i++) {
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'system') {
                    window.localStorage.setItem('systemMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('systemAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'base') {
                    window.localStorage.setItem('baseMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('baseAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'army') {
                    window.localStorage.setItem('armyMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('armyAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'deploy') {
                    window.localStorage.setItem('deployMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('deployAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'scenario') {
                    window.localStorage.setItem('scenarioMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('scenarioAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'file') {
                    window.localStorage.setItem('fileMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('fileAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'efficiency') {
                    window.localStorage.setItem('efficiencyMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('efficiencyAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'directedEnergy') {
                    window.localStorage.setItem('directedEnergyMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('directedEnergyAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'literature') {
                    window.localStorage.setItem('literatureMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('literatureAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'patent') {
                    window.localStorage.setItem('patentMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('patentAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'techPointAnalysis') {
                    window.localStorage.setItem('techPointAnalysisMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('techPointAnalysisAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'techPointCalculate') {
                    window.localStorage.setItem('techPointCalculateMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('techPointCalculateAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'adaptAnalysis') {
                    window.localStorage.setItem('adaptAnalysisMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('adaptAnalysisAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'compareEvaluation') {
                    window.localStorage.setItem('compareEvaluationMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('compareEvaluationAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                  if (res.obj.data.roleAuthorityDOList[i].menuCode == 'systemExperimentManagement') {
                    window.localStorage.setItem('systemExperimentManagementMenuCode', res.obj.data.roleAuthorityDOList[i].menuCode)
                    window.localStorage.setItem('systemExperimentManagementAuthorType', res.obj.data.roleAuthorityDOList[i].authorType)
                    if (res.obj.data.roleAuthorityDOList[i].authorType != '0') {
                      rowList.push(res.obj.data.roleAuthorityDOList[i].menuCode)
                    }
                  }
                }
                window.localStorage.setItem('roleList', rowList)
                // console.log('打印数据1')
              } else if (res.obj.data.roleName == '管理员') {
                window.localStorage.setItem('roleAuth', '管理员')
              }
              // 调用接口获取字典
              store.dispatch('dict/getDictOptions')
              store.dispatch('dict/getCountryOptions')
            }
            // console.log(window.localStorage.getItem('roleAuth'),'aaaaa')
          }).catch(error => {
            this.$message.error(error.toString)
          })

          resolve()
        })
        .catch((error) => {
          reject(error)

        })
    })
  },

  // get user info
  getInfo({ commit, state }) {
    return
    return new Promise((resolve, reject) => {
      getInfo(state.token)
        .then((response) => {
          return
          const { data } = {
            roles: ['admin']
          }

          if (!data) {
            reject('Verification failed, please Login again.')
          }
          const { roles, name, avatar, introduction } = data

          // roles must be a non-empty array
          if (!roles || roles.length <= 0) {
            reject('getInfo: roles must be a non-null array!')
          }
          commit('SET_ROLES', roles)
          commit('SET_NAME', name)
          commit('SET_AVATAR', avatar)
          commit('SET_INTRODUCTION', introduction)
          resolve(data)
        })
        .catch((error) => {
          reject(error)
        })
    })
  },

  getInfo2({ commit, state }) {
    return new Promise((resolve, reject) => {

      setTimeout(() => {
        let roleType = []
        let userType = ''
        let openType = ''
        let accountType = ''
        accountType = window.localStorage.getItem('accountType')  //判断是否是未来指挥官账号  1未来指挥官账号
        userType = window.localStorage.getItem('msgTime').slice(6, 7) //判断是管理员还是普通用户
        openType = window.localStorage.getItem('msgTime1').slice(6, 7) //判断版本是私有化还是普通版本  0普通版本  1私有化版本
        if (userType == '1' && accountType != '1') {
          if (openType == '0') {
            roleType = ['admin1']
          } else {
            roleType = ['admin1', 'private']
          }
        } else {
          roleType = window.localStorage.getItem('roleList').split(',')
        }
        const { data } = {
          data: {
            roles: roleType,
            introduction: 'I am a super administrator',
            avatar:
              '',
            name: usernames
          }
        }

        if (!data) {
          reject('Verification failed, please Login again.')
        }

        const { roles, name, avatar, introduction } = data

        // roles must be a non-empty array
        if (!roles || roles.length <= 0) {
          reject('getInfo: roles must be a non-null array!')
        }

        commit('SET_ROLES', roles)
        commit('SET_NAME', name)
        commit('SET_AVATAR', avatar)
        commit('SET_INTRODUCTION', introduction)
        resolve(data)
      }, 600)

    })
  },

  logout({ commit, state, dispatch }) {
    return new Promise((resolve, reject) => {
      if (state.name == '' || state.name == null) {
        commit('SET_TOKEN', '')
        commit('SET_ROLES', [])
        removeToken()
        resetRouter()
        window.localStorage.clear()
        // reset visited views and cached views
        // to fixed https://github.com/PanJiaChen/vue-element-admin/issues/2485
        dispatch('tagsView/delAllViews', null, { root: true })
        resolve()
      } else {
        let params = new URLSearchParams()
        params.append('account', state.name)
        logout(params)
          .then(() => {
            commit('SET_TOKEN', '')
            commit('SET_ROLES', [])
            removeToken()
            resetRouter()
            window.localStorage.clear()
            // reset visited views and cached views
            // to fixed https://github.com/PanJiaChen/vue-element-admin/issues/2485
            dispatch('tagsView/delAllViews', null, { root: true })
            resolve()

          })
          .catch((error) => {
            reject(error)
          })

      }

    })
  },

  // remove token
  resetToken({ commit }) {
    return new Promise((resolve) => {
      commit('SET_TOKEN', '')
      commit('SET_ROLES', [])
      removeToken()
      resolve()
    })
  },

  // dynamically modify permissions
  async changeRoles({ commit, dispatch }, role) {
    const token = role + '-token'

    commit('SET_TOKEN', token)
    setToken(token)

    const { roles } = await dispatch('getInfo')

    resetRouter()

    // generate accessible routes map based on roles
    const accessRoutes = await dispatch('permission/generateRoutes', roles, {
      root: true
    })
    // dynamically add accessible routes
    router.addRoutes(accessRoutes)

    // reset visited views and cached views
    dispatch('tagsView/delAllViews', null, { root: true })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
