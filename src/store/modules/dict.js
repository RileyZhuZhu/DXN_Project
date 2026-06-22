import { getEnumOptions } from "@/api/directedEnergyProject";
import { countryInfo } from "@/api/equip";

// 从localStorage获取字典数据
const getDictFromStorage = (key) => {
  try {
    const data = localStorage.getItem(key);
    return data ? JSON.parse(data) : [];
  } catch (error) {
    console.error(`获取${ key }字典数据失败:`, error);
    return [];
  }
};

// 保存字典数据到localStorage
const saveDictToStorage = (key, data) => {
  try {
    localStorage.setItem(key, JSON.stringify(data));
  } catch (error) {
    console.error(`保存${ key }字典数据失败:`, error);
  }
};

const state = {
  // 定向能项目类型字典
  projectTypeOptions: getDictFromStorage("projectTypeOptions"),
  // 当前研发阶段字典
  developPhaseOptions: getDictFromStorage("developPhaseOptions"),
  // 国家字典
  countryOptions: getDictFromStorage("countryOptions"),
  // 作战域字典
  combatDomainOptions: getDictFromStorage("combatDomainOptions"),
  // 任务类型字典
  missionTypeOptions: getDictFromStorage("missionTypeOptions"),
  // 战法训法策略字典
  operationalTacticsOptions: getDictFromStorage("operationalTacticsOptions"),
  // 定向能武器熟悉度字典
  weaponFamiliarityOptions: getDictFromStorage("weaponFamiliarityOptions"),
  // 定向能武器字典
  directEnergyWeaponOptions: getDictFromStorage("directEnergyWeaponOptions"),
  // 军种字典
  armyTypeOptions: getDictFromStorage("armyTypeOptions"),
  //选择的场景信息
  selectedScenarioInfo: {}
};


const mutations = {
  SET_STATE_DATA: (state, map) => {
    for (var key in map) {
      state[key] = map[key];
    }
  },
  SET_PROJECT_TYPE: (state, projectTypeOptions) => {
    state.projectTypeOptions = projectTypeOptions;
    saveDictToStorage("projectTypeOptions", projectTypeOptions);
  },
  SET_DEVELOP_PHASE: (state, developPhaseOptions) => {
    state.developPhaseOptions = developPhaseOptions;
    saveDictToStorage("developPhaseOptions", developPhaseOptions);
  },
  SET_COUNTRY: (state, countryOptions) => {
    state.countryOptions = countryOptions;
    saveDictToStorage("countryOptions", countryOptions);
  },
  SET_COMBAT_DOMAIN: (state, combatDomainOptions) => {
    state.combatDomainOptions = combatDomainOptions;
    saveDictToStorage("combatDomainOptions", combatDomainOptions);
  },
  SET_MISSION_TYPE: (state, missionTypeOptions) => {
    state.missionTypeOptions = missionTypeOptions;
    saveDictToStorage("missionTypeOptions", missionTypeOptions);
  },
  SET_OPERATIONAL_TACTICS: (state, operationalTacticsOptions) => {
    state.operationalTacticsOptions = operationalTacticsOptions;
    saveDictToStorage("operationalTacticsOptions", operationalTacticsOptions);
  },
  SET_WEAPON_FAMILIARITY: (state, weaponFamiliarityOptions) => {
    state.weaponFamiliarityOptions = weaponFamiliarityOptions;
    saveDictToStorage("weaponFamiliarityOptions", weaponFamiliarityOptions);
  },
  SET_DIRECT_ENERGY_WEAPON: (state, directEnergyWeaponOptions) => {
    state.directEnergyWeaponOptions = directEnergyWeaponOptions;
    saveDictToStorage("directEnergyWeaponOptions", directEnergyWeaponOptions);
  },
  SET_ARMY_TYPE: (state, armyTypeOptions) => {
    state.armyTypeOptions = armyTypeOptions;
    saveDictToStorage("armyTypeOptions", armyTypeOptions);
  },

};

const actions = {
  setStateData({ commit, state }, map) {
    commit("SET_STATE_DATA", map);
  },

  getDictOptions({ commit }) {
    return new Promise((resolve, reject) => {
      getEnumOptions().then(response => {
        // 配置映射关系，便于维护
        const dictMapping = [
          { value: "定向能项目", mutation: "SET_PROJECT_TYPE" },
          { value: "研发阶段", mutation: "SET_DEVELOP_PHASE" },
          { value: "定向能WQZZ场景", mutation: "SET_COMBAT_DOMAIN" },
          { value: "任务类型", mutation: "SET_MISSION_TYPE" },
          { value: "定向能武器熟悉度", mutation: "SET_WEAPON_FAMILIARITY" },
          { value: "定向能武器", mutation: "SET_DIRECT_ENERGY_WEAPON" },
          { value: "军种", mutation: "SET_ARMY_TYPE" },
          { value: "战法训法策略", mutation: "SET_OPERATIONAL_TACTICS" },
        ];

        // 批量处理字典数据
        dictMapping.forEach(({ value, mutation }) => {
          const item = response.obj.find(item => item.value === value);
          if (item && item.children) {
            commit(mutation, item.children);
          }
        });
        resolve(response);
      }).catch(error => {
        reject(error);
      });
    });
  },
  getCountryOptions({ commit }) {
    return new Promise((resolve, reject) => {
      countryInfo().then(response => {
        commit("SET_COUNTRY", response.obj);
        resolve(response);
      }).catch(error => {
        reject(error);
      });
    });
  }
};
export default {
  namespaced: true,
  state,
  mutations,
  actions
};
