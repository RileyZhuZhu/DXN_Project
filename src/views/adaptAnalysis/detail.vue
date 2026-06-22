 <template>
  <div class="app-container">
    <!-- 顶部步骤栏（使用el-steps组件） -->
    <div class="top-step-bar">
      <el-steps :class="isEditMode ? 'steps-padding' : ''" :active="activeStep" simple v-if="!isViewMode">
        <el-step title="① 定向能武器作战场景设置"></el-step>
        <el-step title="② 定向能作战场景分解" v-if="isAddMode"></el-step>
        <el-step title="③ 定向能武器平台技术点选择" v-if="isAddMode"></el-step>
        <el-step title="② 适配度分析" v-if="isEditMode"></el-step>
        <el-step title="④ 适配度分析" v-if="isAddMode"></el-step>
      </el-steps>
      <div :class="isViewMode ? 'btn-group-add' : 'btn-group'">
        <el-button
          v-if="!isViewMode"
          size="small"
          type="primary"
          @click="prevStep"
          :disabled="activeStep === 0"
        >上一步
        </el-button>
        <el-button
          v-if="!isViewMode"
          size="small"
          type="primary"
          @click="nextStep"
          :disabled="isLastStep"
        >下一步
        </el-button>
        <el-button
          v-if="!isViewMode"
          size="small"
          type="success"
          @click="saveData"
          :disabled="!canSave"
        >保存
        </el-button>
        <el-button
          size="small"
          type="info"
          @click="closeEditPage"
        >关闭
        </el-button>
      </div>
    </div>

    <div v-if="!isViewMode && activeStep === 0" class="form-container">
      <el-form label-position="top" label-suffix="：" :model="formData" :rules="formRules" :ref="formRefName">
        <el-row :gutter="30">
          <el-col :span="10">
            <el-row>
              <el-form-item label="作战场景名称" prop="scenarioName">
                <el-input v-model="formData.scenarioName" placeholder="请输入作战场景名称"></el-input>
              </el-form-item>
            </el-row>
            <el-row>
              <el-form-item label="作战域" prop="combatDomain">
                <el-select v-model="formData.combatDomain" placeholder="请选择作战域" style="width: 100%">
                  <el-option
                    v-for="item in combatDomainOptions"
                    :key="item.id"
                    :label="item.value"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
              </el-form-item>
            </el-row>
            <el-row>
              <el-form-item label="战法训法策略选择" prop="tactic">
                <el-select v-model="formData.tactic" placeholder="请选择战法训法策略" style="width: 100%" multiple collapse-tags>
                  <el-option
                    v-for="item in operationalTacticsOptions"
                    :key="item.id"
                    :label="item.value"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
              </el-form-item>
            </el-row>
            <el-row>
              <el-form-item label="任务类型" prop="missionType">
                <el-select v-model="formData.missionType" placeholder="请选择任务类型" style="width: 100%">
                  <el-option
                    v-for="item in missionTypeOptions"
                    :key="item.id"
                    :label="item.value"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
              </el-form-item>
            </el-row>
            <el-row>
              <el-form-item label="是否为典型场景">
                <el-radio-group v-model="formData.isTypical">
                  <el-radio :label="1">是</el-radio>
                  <el-radio :label="0">否</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-row>
            <el-row>
              <el-form-item label="场景描述" prop="describe">
                <el-input
                  v-model="formData.scenarioDesc"
                  type="textarea"
                  :rows="3"
                  placeholder="请输入场景描述（需包含作战中武器、系统、平台信息，不少于50字符）"
                ></el-input>
              </el-form-item>
            </el-row>
            <el-row>
              <el-form-item label="图片" prop="image">
                <el-upload
                  action="customize"
                  :auto-upload="false"
                  :limit="1"
                  :on-exceed="handleExceed"
                  :before-upload="beforeUpload"
                  :on-change="handleFileChange"
                  :on-remove="handleFileRemove"
                  :file-list="fileList"
                  accept=".jpg,.jpeg,.png"
                  list-type="picture-card"
                >
                  <div class="el-icon-plus">请点击进行上传</div>
                  <div class="el-upload__tip upload-tip-fixed" slot="tip">只能上传.jpg/.png格式文件，且大小不超过10MB，最多上传1张</div>
                </el-upload>
              </el-form-item>
            </el-row>
          </el-col>
          <el-col :span="14">
            <el-row>
              <el-form-item label="其他条件" prop="otherConditions">
                <el-input
                  v-model="formData.otherConditions"
                  type="textarea"
                  :rows="30"
                  placeholder="请输入其他条件（可选填，长度不超过200字符）"
                  maxlength="200"
                  show-word-limit
                ></el-input>
              </el-form-item>
            </el-row>
          </el-col>
        </el-row>
      </el-form>
    </div>
    <!-- 主内容区：左+中+右 布局【核心居中】 -->
    <div v-if="isViewMode || activeStep !== 0" style="height: calc(100% - 70px);overflow-y: auto">
      <div class="main-wrapper">
        <!-- Canvas层用于绘制连接线 -->
        <canvas ref="connectionsCanvas" class="connections-canvas"></canvas>
        <!-- 左侧：场景分解区 -->
        <div class="left-scene-panel" v-if="formData.scenarioName">
          <p class="scene-tip" v-if="!isViewMode">点击【+】进行场景分解</p>
          <div class="scene-card" ref="scenarioCard">
            <span ref="scenarioName" class="scene-name">{{ formData.scenarioName }}</span>
            <i v-if="!isViewMode && showAddButton" class="el-icon-circle-plus-outline icon-add" @click="addNewStep"></i>
          </div>
        </div>

        <!-- 中间核心：思维导图区（上下居中+连线无错位） -->
        <div class="mind-map-main" ref="mindMapContainer">
          <!-- 动态渲染思维导图节点组 -->
          <div class="map-node-group" v-for="(step, index) in mindMapData" :key="step.id">
            <div class="parent-node" :ref="'parent-' + index">
              <el-input
                v-if="!isViewMode"
                type="textarea"
                v-model="step.stepName"
                class="step-name-input"
                placeholder="请输入步骤名称"
                :rows="1"
                autosize
              ></el-input>
              <span v-else class="step-name">{{ step.stepName }}</span>
              <i v-if="!isViewMode && showGearIcon" class="el-icon-setting" :class="isAddMode ? 'icon-gear-center' : 'icon-gear'"
                 @click="settingStep(step)"></i>
              <i
                v-if="!isViewMode && showDeleteIcon"
                :class="isAddMode ? 'icon-center' : 'icon-dot'"
                class="el-icon-delete"
                @click="deleteStep(index)"
              ></i>
            </div>
            <div class="child-node-list">
              <div class="child-node-container" v-for="(child, childIndex) in step.adaptabilityAnalyses" :key="childIndex">
                <div class="child-node" :ref="'child-' + index + '-' + childIndex">
                  {{ isViewMode ? (child.type === 1 ? child.technologicalValue : child.weaponValue) : child.name }}
                </div>
                <!-- 技术点评分子节点 -->
                <template v-if="isAddMode">
                  <div
                    v-if="child.type === 1"
                    class="score-node"
                    :ref="'score-' + index + '-' + childIndex"
                    :class="activeStep === 3 ? 'adaptability-bgc' : ''"
                  >
                    <template v-if="showScoreInput">
                      <p class="score-title">技术成熟度评分
                        <el-input-number
                          placeholder="1-10分"
                          v-model="child.maturity"
                          :min="0"
                          :max="10"
                          :controls="false"
                          size="mini"
                          :formatter="value => Number.isInteger(value) ? value : value.toFixed(2)"
                          :parser="value => parseFloat(value)"
                        ></el-input-number>
                      </p>
                      <p class="score-title" style="margin: 5px 0;">技术创新水平评分
                        <el-input-number
                          placeholder="1-10分"
                          v-model="child.innovation"
                          :min="0"
                          :max="10"
                          :controls="false"
                          :formatter="value => Number.isInteger(value) ? value : value.toFixed(2)"
                          :parser="value => parseFloat(value)"
                          size="mini"
                        ></el-input-number>
                      </p>
                      <p class="score-title">技术附加值评分
                        <el-input-number
                          placeholder="1-10分"
                          v-model="child.enhance"
                          :min="0"
                          :max="10"
                          :controls="false"
                          :formatter="value => Number.isInteger(value) ? value : value.toFixed(2)"
                          :parser="value => parseFloat(value)"
                          size="mini"
                        ></el-input-number>
                      </p>
                    </template>
                    <template v-if="showAdaptabilityResult">
                      <p class="adaptability-title">适配度 {{ (child.adaptabilityScore * 100).toFixed(2) }}%</p>
                    </template>
                  </div>
                </template>
                <template v-if="isEditMode">
                  <div v-if="child.type === 1" class="score-node" :ref="'score-' + index + '-' + childIndex">
                    <template v-if="showEditScoreInput">
                      <p class="score-title">技术成熟度评分
                        <el-input-number
                          placeholder="1-10分"
                          v-model="child.maturity"
                          :min="0"
                          :max="10"
                          :controls="false"
                          :formatter="value => Number.isInteger(value) ? value : value.toFixed(2)"
                          :parser="value => parseFloat(value)"
                          size="mini"
                        ></el-input-number>
                      </p>
                      <p class="score-title" style="margin: 5px 0;">技术创新水平评分
                        <el-input-number
                          placeholder="1-10分"
                          v-model="child.innovation"
                          :min="0"
                          :max="10"
                          :controls="false"
                          :formatter="value => Number.isInteger(value) ? value : value.toFixed(2)"
                          :parser="value => parseFloat(value)"
                          size="mini"
                        ></el-input-number>
                      </p>
                      <p class="score-title">技术附加值评分
                        <el-input-number
                          placeholder="1-10分"
                          v-model="child.enhance"
                          :min="0"
                          :max="10"
                          :controls="false"
                          :formatter="value => Number.isInteger(value) ? value : value.toFixed(2)"
                          :parser="value => parseFloat(value)"
                          size="mini"
                        ></el-input-number>
                      </p>
                    </template>
                    <template v-if="showAdaptabilityResult">
                      <p class="adaptability-title">适配度 {{ (child.adaptabilityScore * 100).toFixed(2) }}%</p>
                    </template>
                  </div>
                </template>
                <template v-if="isViewMode">
                  <div
                    v-if="child.type === 1"
                    class="score-node adaptability-bgc"
                    :ref="'score-' + index + '-' + childIndex"
                  >
                    <p class="adaptability-title">适配度 {{ (child.adaptabilityScore * 100).toFixed(2) }}%</p>
                  </div>
                </template>
              </div>
            </div>
          </div>
        </div>

      </div>
    </div>

    <el-drawer
      title="我是标题"
      :visible.sync="drawer"
      :with-header="false"
      :wrapper-closable="false"
    >
      <div class="info-title">选择定向能武器和关键技术点</div>

      <!--武器选择-->
      <div class="selection-container">
        <div class="selection-item">
          <div class="selection-title">武器选择：</div>
           <!-- 2026.6.1 单选改多选 -->
           <el-checkbox-group v-model="selectedWeapon" @change="handleWeaponChange">
            <el-checkbox
              v-for="item in weaponList"
              :label="item.id"
              :value="item.id"
              :key="item.id"
            >{{ item.name }}
            </el-checkbox>
          </el-checkbox-group>
        </div>

        <!--技术点选择-->
        <div class="selection-item">
          <div class="selection-title">技术点热度推荐：</div>
          <el-checkbox-group v-model="selectedTechPoints">
            <el-checkbox
              v-for="(item, index) in technologicalList"
              :label="item.id"
              :value="item.id"
              :key="item.id"
            >{{ item.name }}
              <span v-if="index === 0" class="star-rating">★★★</span>
              <span v-else-if="index === 1" class="star-rating">★★</span>
              <span v-else-if="index === 2" class="star-rating">★</span>
            </el-checkbox>
          </el-checkbox-group>
        </div>
      </div>

      <!-- 底部按钮区 -->
      <div class="drawer-footer">
        <el-button @click="drawer = false">取消</el-button>
        <el-button type="primary" @click="confirmSelection">确认</el-button>
      </div>
    </el-drawer>

    <!-- 适配度计算进度条对话框 -->
    <el-dialog
      title="适配度计算中"
      :visible.sync="progressVisible"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      :show-close="false"
      width="30%"
    >
      <div style="padding: 20px 0;">
        <el-progress :stroke-width="26" :percentage="progressPercentage" :text-inside="true"></el-progress>
        <p style="text-align: center; margin-top: 20px;">{{ progressPercentage < 100 ? '正在计算适配度，请稍候...' : '计算完成！' }}</p>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapActions, mapState } from "vuex";
import { addScenario, calculateAdaptation, getScenarioDetail, getWeaponAndTechnological, updateScenario } from "@/api/adaptAnalysis";

export default {
  name: "ScenarioDetail",
  data() {
    return {
      mode: "add", // add, edit, view
      activeStep: 0, // 当前激活的步骤索引
      formData: { isTypical: 0, tactic: [] }, // 场景表单数据
      fileList: [], // 上传文件列表
      progressVisible: false, // 进度条是否显示
      progressPercentage: 0, // 进度百分比
      progressTimer: null, // 进度条定时器
      // 表单验证规则
      formRules: {
        scenarioName: [
          { required: true, message: "作战场景名称为必填项，请补充完整", trigger: "blur" },
          { min: 1, max: 50, message: "名称长度需在 1-50 字符之间，请调整", trigger: "blur" },
          { pattern: /^[^！@#$%^&*]+$/, message: "名称不可包含！@#$%^&* 等特殊字符", trigger: "blur" }
        ],
        combatDomain: [
          { required: true, message: "作战域为必填项，请选择", trigger: "change" }
        ],
        //tactic是多选 帮我修改校验规则

        tactic: [
          {
            type: "array",
            minLength: 1,
            message: "战法训法策略为必填项，请至少选择一项",
            trigger: ["change", "blur"],
            required: true,
          }
        ],
        missionType: [
          { required: true, message: "任务类型为必填项，请选择", trigger: "change" }
        ],
        scenarioDesc: [
          { min: 50, message: "场景描述需不少于50字符，请补充", trigger: "blur" }
        ],
        image: [
          { required: true, message: "图片为必填项，请上传图片", trigger: "change" }
        ],
        otherConditions: [
          { max: 200, message: "其他条件描述需≤200字符", trigger: "blur" }
        ]
      },
      mindMapData: [
        {
          stepName: "环节1：探测、跟踪与识别",
          stepOrder: 0,
          adaptabilityAnalyses: []
        },
        {
          stepName: "环节2：威胁评估与瞄准决策",
          stepOrder: 1,
          adaptabilityAnalyses: []
        },
        {
          stepName: "环节3：波束控制与精准辐照",
          stepOrder: 2,
          adaptabilityAnalyses: []
        },
        {
          stepName: "环节4：效果评估与反馈",
          stepOrder: 3,
          adaptabilityAnalyses: []
        }
      ],
      // 武器选择数据
      weaponList: [],
      // 技术点选择数据
      technologicalList: [],
      copyTechnologicalList: [],
      // 当前设置的步骤
      currentEditingStep: {},
      drawer: false,
      selectedWeapon: [], // 选中的武器
      selectedTechPoints: [] // 选中的技术点
    };
  },
  computed: {
    ...mapState("dict", ["combatDomainOptions", "missionTypeOptions", "operationalTacticsOptions"]),
    // 表单引用名称
    formRefName() {
      return "detailForm";
    },
    // 是否是最后一步
    isLastStep() {
      if (this.mode === "add") {
        return this.activeStep === 3;
      } else if (this.mode === "edit") {
        return this.activeStep === 2;
      }
      return true;
    },
    // 是否可以保存
    canSave() {
      if (this.mode === "add") {
        return this.activeStep === 3;
      } else if (this.mode === "edit") {
        return this.activeStep === 2;
      }
      return false;
    },
    // 是否显示添加按钮
    showAddButton() {
      if (this.mode === "add") {
        return this.activeStep === 1;
      } else if (this.mode === "edit") {
        return this.activeStep !== 2;
      }
      return false;
    },
    // 是否显示设置按钮
    showGearIcon() {
      if (this.mode === "add") {
        return this.activeStep === 2;
      } else if (this.mode === "edit") {
        return this.activeStep !== 2;
      }
      return false;
    },
    // 是否显示删除按钮
    showDeleteIcon() {
      if (this.mode === "add") {
        return this.activeStep === 1;
      } else if (this.mode === "edit") {
        return this.activeStep !== 2;
      }
      return false;
    },
    // 是否为新增模式
    isAddMode() {
      return this.mode === "add";
    },
    // 是否为编辑模式
    isEditMode() {
      return this.mode === "edit";
    },
    // 是否为查看模式
    isViewMode() {
      return this.mode === "view";
    },
    // 是否显示评分输入（新增模式且步骤为2）
    showScoreInput() {
      return this.isAddMode && this.activeStep === 2;
    },
    // 是否显示适配度结果（新增模式且步骤为3，或编辑模式且步骤为2）
    showAdaptabilityResult() {
      return (this.isAddMode && this.activeStep === 3) ||
        (this.isEditMode && this.activeStep === 2);
    },
    // 是否显示评分输入（编辑模式且步骤为1）
    showEditScoreInput() {
      return this.isEditMode && this.activeStep === 1;
    }
  },
  watch: {
    // 监听mindMapData 如果有变化，重新绘制连接线
    mindMapData: {
      immediate: true,
      deep: true,
      handler(newValue, oldValue) {
        if (newValue) {
          this.$nextTick(() => {
            this.drawAllConnections();
          });
        }
      }
    },
    // 监听activeStep变化，当切换到步骤1时绘制连接线
    activeStep: {
      handler(newValue, oldValue) {
        if (newValue === 1 || newValue === 2 || newValue === 3) {
          this.$nextTick(() => {
            this.drawAllConnections();
          });
        }
      }
    },
    // 监听文件上传列表 如果fileList.length > 0 清除表单验证规则提示
    "fileList": {
      deep: true,
      handler(newVal, oldVal) {
        if (newVal.length && this.$refs[this.formRefName]) {
          this.$refs[this.formRefName].clearValidate(["image"]);
        }
      }
    }
  },
  created() {
    // 根据路由参数确定模式
    const mode = this.$route.query.mode || "add";
    this.mode = mode;

    // 如果是编辑或查看模式，获取场景详情
    if (mode === "edit" || mode === "view") {
      this.mindMapData = [];
      this.getScenarioDetail();
    }
  },
  mounted() {
    this.getWeaponAndTechnologicalData();
    // 初始化Canvas尺寸和绘制连接线
    this.$nextTick(() => {
      setTimeout(() => {
        if (this.activeStep === 1 || this.isViewMode) {
          this.drawAllConnections();
        }
        // 监听窗口大小变化，重新绘制连接线
        window.addEventListener("resize", this.handleResize);
        // 初始化文本溢出状态
        this.$forceUpdate();
      }, 100);
    });
  },
  beforeDestroy() {
    // 移除事件监听
    window.removeEventListener("resize", this.handleResize);
  },
  methods: {
    ...mapActions("dict", ["setStateData"]),

    // 获取场景详细信息
    async getScenarioDetail() {
   /*   const loading = this.$loading({
        lock: true,
        text: "请求中...",
        spinner: "el-icon-loading",
        background: "rgba(0, 0, 0, 0.7)"
      });*/
      const id = this.$route.query.id;
      const response = await getScenarioDetail({ id: id });
      if (response.code !== 200) {
        this.$message.error(response.message);
        // loading.close();
        return;
      }
      this.formData = response.obj;
      // 处理tactic字段，将逗号分隔的字符串转换为数组 并id转数字类型
      this.formData.tactic = this.formData.tactic.split(',').map(id => Number(id));
  
      this.mindMapData = response.obj.scenarioSteps || [];

      // 2026.6.2 处理mindMapData中的adaptabilityAnalyses数据
      if (this.mindMapData.length > 0) {
        this.mindMapData.forEach(step => {
          if (step.adaptabilityAnalyses && step.adaptabilityAnalyses.length > 0) {
            const arr = step.adaptabilityAnalyses.filter(item => item.type === 0);
            if (arr.length > 1) {
              // 合并数据 name  weaponId weaponValue 中间用和连接 只保留一条数据
              const weaponIds = arr.map(item => item.weaponId).join('和');
              const weaponValues = arr.map(item => item.weaponValue).join('和');
              const names = arr.map(item => item.name).join('和');

              //只保留第一条数据 并重新赋值 name weaponId weaponValue
              arr[0].weaponId = weaponIds;
              arr[0].weaponValue = weaponValues;
              arr[0].name = names;

              // 找到第一个type为0的元素在原数组中的索引
              const firstIndex = step.adaptabilityAnalyses.findIndex(item => item.type === 0);
              //只保留第一条数据 并删除其他type为0的数据
              if (firstIndex !== -1) {
                step.adaptabilityAnalyses.splice(firstIndex + 1, arr.length - 1);
              }
            }
          }
        });

      }

      // 处理图片回显 - 支持base64格式
      if (this.formData.image) {
        if (this.formData.image.startsWith("data:image")) {
          this.fileList = [{
            name: "image.jpg",
            url: this.formData.image
          }];
        } else {
          this.fileList = [{
            name: "image.jpg",
            url: this.formData.image
          }];
        }
      }

      // 为mindMapData中的adaptabilityAnalyses添加name属性
      this.mindMapData.forEach(step => {
        if (step.adaptabilityAnalyses && step.adaptabilityAnalyses.length > 0) {
          step.adaptabilityAnalyses.forEach(item => {
            // 根据type类型设置name属性
            if (item.type === 0) {
              item.name = item.weaponValue;
            } else if (item.type === 1) {
              item.name = item.technologicalValue;
            }
          });
        }
      });

      // loading.close();
    },

    // 获取定向能和武器技术点数据
    async getWeaponAndTechnologicalData() {
      const response = await getWeaponAndTechnological();
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      this.weaponList = response.obj.weaponList;
      //2026.6.1 复制技术点数据  用于后续过滤
      this.copyTechnologicalList = response.obj.technologicalList;
 
    },

    // 2026.6.2处理武器选择变化  过滤出对应的技术点 并排序
    handleWeaponChange() {
      this.technologicalList = [];
      //根据选择的selectedWeapon 过滤出对应的技术点 
      if(this.selectedWeapon.length > 0) {
        this.selectedWeapon.forEach(item => {
          this.technologicalList.push(...this.copyTechnologicalList[item]);
        });
        // 按照 score 降序排序
        this.technologicalList.sort((a, b) => Number(b.score) - Number(a.score));
      }
      this.selectedTechPoints = [];
      //任务勾选  this.selectedTechPoints 前3个 id
      this.selectedTechPoints = this.technologicalList.slice(0, 3).map(item => item.id);
    },

    // 关闭编辑页面
    closeEditPage() {
      this.$router.push("/adaptAnalysis/index");
    },

    // 上一步
    prevStep() {
      if (this.activeStep > 0) {
        // 新增模式下，从步骤2回到步骤1时，清空所有步骤的adaptabilityAnalyses
        if (this.isAddMode && this.activeStep === 2) {
          this.mindMapData.forEach(step => {
            step.adaptabilityAnalyses = [];
          });
        }
        this.activeStep--;
      }
    },
    // 下一步
    nextStep() {
      
      // 判断是否需要计算适配度
      const shouldCalculateAdaptability =
        (this.mode === "add" && this.activeStep === 2) ||
        (this.mode === "edit" && this.activeStep === 1);

      // 如果是第一步，需要验证表单
      if (this.activeStep === 0) {
        this.$refs[this.formRefName].validate((valid) => {
          if (valid) {
            this.handleNextStepAction(shouldCalculateAdaptability);
          } else {
            this.$message.error("请正确填写表单信息后再进行下一步");
            return false;
          }
        });
      } else if ((this.isAddMode && this.activeStep === 2) || this.isEditMode && this.activeStep === 1) {
        // 新增模式下，从步骤1到步骤2时，检查是否设置了武器和技术点
        if (!this.hasWeaponOrTechPoints()) {
          this.$message.error("请先设置武器和技术点后再进行下一步");
          return;
        }
        this.handleNextStepAction(shouldCalculateAdaptability);
      } else {
        this.handleNextStepAction(shouldCalculateAdaptability);
      }
    },

    // 处理下一步操作
    handleNextStepAction(shouldCalculate) {
      // 使用计算属性判断是否需要计算适配度
      if (shouldCalculate || this.showAdaptabilityResult) {
        this.calculateAdaptability();
      } else if (this.activeStep < 4) {
        this.activeStep++;
      }
    },

    // 检查是否设置了武器和技术点
    hasWeaponOrTechPoints() {
      // 检查所有步骤中是否有武器或技术点
      return this.mindMapData.some(step => {
        return step.adaptabilityAnalyses && step.adaptabilityAnalyses.length > 0;
      });
    },

    //2026.6.2 处理多选的武器  拆分数据
    handleMindMapData() {
      this.mindMapData.forEach(step => {
        if (step.adaptabilityAnalyses && step.adaptabilityAnalyses.length > 0) {
          step.adaptabilityAnalyses.forEach((item, index) => {
            // 先检查 weaponId 是否为字符串且包含 '和'
            const weaponIdStr = String(item.weaponId);
            const weaponValueStr = String(item.weaponValue || '');
            if (weaponIdStr.includes('和') && index === 0) {
              //则把第一条数据拆分成两条数据  name  weaponId weaponValue 都从和拆分 取第一元素  然和第二个元素 从新生成一条新的数据 插入第一条数据后面
              // 例如  weaponId 1,2,3  weaponValue 1,2,3  则拆分成  weaponId 1 weaponValue 1 weaponId 2 weaponValue 2 weaponId 3 weaponValue 3 
              const weaponIds = weaponIdStr.split('和').map(id => Number(id));
              const weaponValues = weaponValueStr.split('和').map(name => name.trim());

              // 更新第一条数据的 weaponId 和 weaponValue 为第一个元素
              item.weaponId = weaponIds[0];
              item.weaponValue = weaponValues[0];
              item.name = weaponValues[0];
              // 遍历插入剩余的数据（从第二个元素开始）
              for (let i = 1; i < weaponIds.length && i < weaponValues.length; i++) {
                step.adaptabilityAnalyses.splice(index + i, 0, {
                  ...item,
                  weaponId: weaponIds[i],
                  weaponValue: weaponValues[i],
                  name: weaponValues[i]
                });
              }
            }
          });
        }
      });
    },

    // 计算适配度
    async calculateAdaptability() {
      // 显示进度条
      this.progressVisible = true;
      this.progressPercentage = 0;

      // 记录请求开始时间
      const startTime = Date.now();

      // 根据请求时间更新进度条
      this.progressTimer = setInterval(() => {
        const elapsed = Date.now() - startTime;
        // 根据已过时间计算进度百分比，每秒增加20%
        this.progressPercentage = Math.min(Math.floor(elapsed / 1000 * 20), 95);
      }, 100);
      
      // 处理tactic字段，将数组转换为逗号分隔的字符串
      this.formData.tactic = this.formData.tactic.join(',');

      //2026.6.1  处理 this.mindMapData 数据  判断 adaptabilityAnalyses 里面第一条数据  weaponId 是否有和 如果有则把第一条数据c拆分成两条数据  name   weaponId weaponValue 都从和拆分
      this.handleMindMapData();
      
      const data = {
        ...this.formData,
        scenarioSteps: this.mindMapData
    
      };

      try {
        const response = await calculateAdaptation(data);

        // 清除定时器
        clearInterval(this.progressTimer);

        if (response.code !== 200) {
          this.$message.error(response.message);
          // 进度条跳转到100%
          this.progressPercentage = 100;
          // 延迟关闭弹窗
          setTimeout(() => {
            this.progressVisible = false;
          }, 500);
          return;
        }

        this.formData = response.obj;
        let copyMindMapData = response.obj.scenarioSteps;

        //2026.6.2 判断response.obj.scenarioSteps  adaptabilityAnalyses type 为0 的有几条数据 如果有两条 则合并数据 name  weaponId weaponValue 中间用和连接 只保留一条数据
        copyMindMapData.forEach(step => {
          if (step.adaptabilityAnalyses && step.adaptabilityAnalyses.length > 0) {
            const arr = step.adaptabilityAnalyses.filter(item => item.type === 0);
            if (arr.length > 1) {
              // 合并数据 name  weaponId weaponValue 中间用和连接 只保留一条数据
              const weaponIds = arr.map(item => item.weaponId).join('和');
              const weaponValues = arr.map(item => item.weaponValue).join('和');
              const names = arr.map(item => item.name).join('和');

              //只保留第一条数据 并重新赋值 name weaponId weaponValue
              arr[0].weaponId = weaponIds;
              arr[0].weaponValue = weaponValues;
              arr[0].name = names;

              // 找到第一个type为0的元素在原数组中的索引
              const firstIndex = step.adaptabilityAnalyses.findIndex(item => item.type === 0);
              //只保留第一条数据 并删除其他type为0的数据
              if (firstIndex !== -1) {
                step.adaptabilityAnalyses.splice(firstIndex + 1, arr.length - 1);
              }
            }
          }
        });

        this.mindMapData = copyMindMapData;
    
        // 请求成功，将进度条设置为100%
        this.progressPercentage = 100;

        // 延迟关闭进度条，让用户看到100%的状态
        setTimeout(() => {
          this.progressVisible = false;
          this.activeStep++;
        }, 500);
      } catch (error) {
        // 清除定时器
        clearInterval(this.progressTimer);
        this.$message.error('计算适配度失败，请重试');
        // 进度条跳转到100%
        this.progressPercentage = 100;
        // 延迟关闭弹窗
        setTimeout(() => {
          this.progressVisible = false;
        }, 500);
      }
    },

    // 处理文件数量超出限制
    handleExceed(files, fileList) {
      this.$message.error("最多只能上传1张图片，请先删除已上传的图片");
    },
    // 处理文件变化
    handleFileChange(file, fileList) {
      // 当文件状态变化时，清除图片字段的校验错误
      this.fileList = fileList;
      // 将图片转换为base64
      const reader = new FileReader();
      reader.readAsDataURL(file.raw);
      reader.onload = (e) => {
        this.formData = { ...this.formData, image: e.target.result };
      };
    },
    // 文件列表移除事件
    handleFileRemove(file, fileList) {
      this.fileList = [];
      this.formData = { ...this.formData, image: null };
    },
    // 上传前校验
    beforeUpload(file) {
      const isJpgOrPng = file.type === "image/jpeg" || file.type === "image/png";
      const isLt10M = file.size / 1024 / 1024 < 10;

      if (!isJpgOrPng) {
        this.$message.error("格式错误：仅支持.jpg/.png 格式，请更换文件");
        return false;
      }
      if (!isLt10M) {
        this.$message.error("大小超限：图片大小需≤10MB，请压缩后上传");
        return false;
      }

      return true;
    },

    // 保存数据
    async saveData() {
      //2026.6.2 处理多选的武器  拆分数据
      this.handleMindMapData();
      
      const data = {
        ...this.formData,
        scenarioSteps: this.mindMapData
      };

      let response;
      if (this.isAddMode) {
        response = await addScenario(data);
      } else if (this.isEditMode) {
        response = await updateScenario(data);
      }

      if (response.code !== 200) return this.$message.error(response.message);
      this.$router.push("/adaptAnalysis/index");
      this.$message.success("保存成功");
    },

    // 添加新步骤
    addNewStep() {
      const stepCount = this.mindMapData.length;
      const newStep = {
        stepName: `环节${ stepCount + 1 }：新添加步骤`,
        stepOrder: stepCount + 1,
        adaptabilityAnalyses: [],
      };
      this.mindMapData.push(newStep);
    },

    // 步骤设置
    settingStep(step) {
      this.currentEditingStep = step;
      this.drawer = true;
      // 如果当前步骤已有武器和技术点，则预填充选择
      if (step.adaptabilityAnalyses && step.adaptabilityAnalyses.length > 0) {
        // 查找武器
        const weapon = step.adaptabilityAnalyses.find(item => item.type === 0);

        if (weapon) {
          // 2026.6.2 判断 weaponId 里面是否有 '和'  如果有 则拆分成多个武器
          const weaponIdStr = String(weapon.weaponId);
          if (weaponIdStr.includes('和')) {
            const weaponIds = weaponIdStr.split('和').map(id => Number(id));
            this.selectedWeapon = weaponIds.filter(id => {
              return this.weaponList.some(w => w.id === id);
            });
          } else {
            const weaponId = Number(weapon.weaponId);
            const foundWeapon = this.weaponList.find(w => w.id === weaponId);
            this.selectedWeapon = foundWeapon ? [weaponId] : [];
          }
        }

        //2026.6.2 根据 this.selectedWeapon 获取技术点热度数据
        this.handleWeaponChange();

        // 查找技术点
        const techPoints = step.adaptabilityAnalyses.filter(item => item.type === 1);
        if (techPoints.length > 0) {
          const techPointIds = techPoints.map(item => item.technologicalId);
          this.selectedTechPoints = techPointIds.map(id => {
            const techPoint = this.technologicalList.find(t => t.id === id);
            return techPoint ? techPoint.id : id;
          });
        }
      } else {
        // 清空选择
        this.selectedWeapon = [];
        //2026.6.2 清空技术点选择 及技术点热度数据列表
        this.selectedTechPoints = [];
        this.technologicalList = [];

        // 新增模式：自动勾选技术点热度推荐前三项（不足3项则全选）
        if (this.isAddMode && this.technologicalList.length > 0) {
          const autoCount = Math.min(3, this.technologicalList.length);
          this.selectedTechPoints = this.technologicalList.slice(0, autoCount).map(item => item.id);
        } else {
          this.selectedTechPoints = [];
        }
      }
    },

    // 确认选择武器和技术点
    confirmSelection() {
      // 检查是否选择了武器和技术点
      if (this.selectedWeapon.length === 0) {
        this.$message.error("请选择武器");
        return;
      }

      if (this.selectedTechPoints.length === 0) {
        this.$message.error("请至少选择一个技术点");
        return;
      }

      // 找到当前正在设置的步骤
      const currentStepIndex = this.mindMapData.findIndex(step => {
        return step.stepOrder === this.currentEditingStep.stepOrder;
      });

      if (currentStepIndex === -1) {
        this.$message.error("未找到当前步骤，请重试");
        return;
      }

      // 获取当前步骤
      const currentStep = this.mindMapData[currentStepIndex];

      // 清空当前步骤的adaptabilityAnalyses
      currentStep.adaptabilityAnalyses = [];

      //  2026.6.1 添加选中的武器 到adaptabilityAnalyses 武器只拼接一条数据 武器名称 、 武器id 之间用和连接 
      // weaponIds和连接
      const weaponIds = this.selectedWeapon.map(weaponId => {
        const weapon = this.weaponList.find(w => w.id === weaponId);
        return weapon.id;
      }).join("和");
        // weaponNames和连接
        const weaponNames = this.selectedWeapon.map(weaponId => {
          const weapon = this.weaponList.find(w => w.id === weaponId);
          return weapon.name;
        }).join("和");
      
      currentStep.adaptabilityAnalyses.push({
        name: weaponNames,
        weaponValue: weaponNames,
        weaponId: weaponIds,
        order: 0,
        type: 0
      });
  
      // 添加选中的技术点
      this.selectedTechPoints.forEach((techPointId, index) => {
        const techPoint = this.technologicalList.find(t => t.id === techPointId);
        currentStep.adaptabilityAnalyses.push({
          name: techPoint.name,
          technologicalValue: techPoint.name,
          maturity: techPoint.maturity,
          enhance: techPoint.enhance,
          innovation: techPoint.innovation,
          technologicalId: techPoint.id,
          order: index + 1,
          type: 1
        });
      });

      // 重置选择状态
      this.selectedWeapon = [];
      this.selectedTechPoints = [];

      // 关闭抽屉
      this.drawer = false;
    },

    // 删除步骤
    deleteStep(index) {
      this.$confirm("确定要删除此步骤吗?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(_ => {
        this.mindMapData.splice(index, 1);
      }).catch(_ => {
        this.$message.info("已取消删除");
      });
    },

    // 处理窗口大小变化
    handleResize() {
      this.$nextTick(() => {
        this.drawAllConnections();
        // 重新计算文本溢出状态，强制更新视图
        this.$forceUpdate();
      });
    },

    // 绘制所有连接线
    drawAllConnections() {
      const canvas = this.$refs.connectionsCanvas;
      const mainWrapper = document.querySelector(".main-wrapper");

      // 基础检查和初始化
      if (!canvas || !mainWrapper || (this.mode !== "view" && this.activeStep === 0)) return;

      // 设置Canvas尺寸与样式
      canvas.width = mainWrapper.offsetWidth;
      canvas.height = mainWrapper.offsetHeight;
      Object.assign(canvas.style, {
        position: "absolute",
        top: "0",
        left: "0",
        zIndex: "1",
        pointerEvents: "none"
      });

      const ctx = canvas.getContext("2d");
      if (!ctx) return;

      ctx.clearRect(0, 0, canvas.width, canvas.height);

      // 绘制场景到所有步骤的连线
      this.drawScenarioToAllSteps();

      // 绘制父节点到子节点的连线
      this.mindMapData.forEach((step, index) => {
        // 获取父节点元素和位置
        const parentRef = this.$refs["parent-" + index];
        if (!parentRef || !parentRef[0]) return;

        const parentEl = parentRef[0];
        const containerRect = mainWrapper.getBoundingClientRect();
        const parentRect = parentEl.getBoundingClientRect();
        const parentPos = {
          x: parentRect.right - containerRect.left,
          y: parentRect.top + parentRect.height / 2 - containerRect.top
        };

        // 遍历子节点，绘制连接线
        step.adaptabilityAnalyses?.forEach((child, childIndex) => {
          const childRef = this.$refs["child-" + index + "-" + childIndex];
          if (!childRef || !childRef[0]) return;

          const childEl = childRef[0];
          const childRect = childEl.getBoundingClientRect();
          const childPos = {
            x: childRect.left - containerRect.left,
            y: childRect.top + childRect.height / 2 - containerRect.top
          };

          // 绘制父节点到子节点的连接线
          this.drawConnection(parentPos, childPos);

          // 如果是技术点，绘制到评分节点的连线
          if (child.type === 1) {
            const scoreRef = this.$refs["score-" + index + "-" + childIndex];
            if (scoreRef && scoreRef[0]) {
              const scoreEl = scoreRef[0];
              const scoreRect = scoreEl.getBoundingClientRect();
              const scorePos = {
                x: scoreRect.left - containerRect.left,
                y: scoreRect.top + scoreRect.height / 2 - containerRect.top
              };

              // 绘制技术点到评分节点的直线连接
              this.drawConnection(
                { x: childPos.x + 50, y: childPos.y },
                { x: scorePos.x, y: scorePos.y },
                "straight"
              );
            }
          }
        });
      });
    },

    // 绘制场景到所有步骤的连线
    drawScenarioToAllSteps() {
      const canvas = this.$refs.connectionsCanvas;
      const mainWrapper = document.querySelector(".main-wrapper");
      const scenarioRef = this.$refs.scenarioCard;

      // 基础检查
      if (!canvas || !mainWrapper || !scenarioRef) return;

      // 获取位置信息
      const containerRect = mainWrapper.getBoundingClientRect();
      const scenarioRect = scenarioRef.getBoundingClientRect();
      const scenarioPos = {
        x: scenarioRect.right - containerRect.left,
        y: scenarioRect.top + scenarioRect.height / 2 - containerRect.top
      };

      // 为每个步骤绘制连线
      this.mindMapData.forEach((step, index) => {
        const stepRef = this.$refs["parent-" + index];
        if (!stepRef || !stepRef[0]) return;

        const stepEl = stepRef[0];
        const stepRect = stepEl.getBoundingClientRect();
        const stepPos = {
          x: stepRect.left - containerRect.left,
          y: stepRect.top + stepRect.height / 2 - containerRect.top
        };

        // 计算中间点并绘制连线
        const midX = scenarioPos.x + (stepPos.x - scenarioPos.x) / 2;
        this.drawCustomConnection(scenarioPos, stepPos, midX);
      });
    },

    // 自定义连线绘制方法，确保场景到步骤的连线完整显示
    drawCustomConnection(start, end, midX) {
      const canvas = this.$refs.connectionsCanvas;
      if (!canvas) return;

      const ctx = canvas.getContext("2d");
      if (!ctx) return;

      // 设置绘制样式并绘制折线
      Object.assign(ctx, {
        strokeStyle: "rgb(8,174,248)",
        lineWidth: 2,
        setLineDash: []
      });

      ctx.beginPath();
      ctx.moveTo(start.x, start.y);
      ctx.lineTo(midX, start.y);
      ctx.lineTo(midX, end.y);
      ctx.lineTo(end.x, end.y);
      ctx.stroke();
    },

    // 绘制连接线
    drawConnection(start, end, type = "polyline") {
      const canvas = this.$refs.connectionsCanvas;
      if (!canvas) return;

      const ctx = canvas.getContext("2d");
      if (!ctx) return;

      // 设置绘制样式
      Object.assign(ctx, {
        strokeStyle: "rgb(8,174,248)",
        lineWidth: 2,
        setLineDash: []
      });

      // 根据类型绘制连接线
      ctx.beginPath();
      ctx.moveTo(start.x, start.y);

      if (type === "straight") {
        // 绘制直线
        ctx.lineTo(end.x, end.y);
      } else {
        // 默认绘制折线
        const midX = (start.x + end.x) / 2;
        ctx.lineTo(midX, start.y);
        ctx.lineTo(midX, end.y);
        ctx.lineTo(end.x, end.y);
      }

      ctx.stroke();
    }
  }
};
</script>

<style scoped lang="scss">

/* ========== 顶部步骤栏样式 ========== */
.top-step-bar {
  height: 60px;
  display: flex;
  align-items: center;
  padding-left: 20px;;
  border-bottom: 1px solid #CED4DA;
  margin-bottom: 20px; /* 与主内容区拉开间距 */
}

/* el-steps样式调整 */
::v-deep .el-steps--simple {
  flex: 1;
  margin-right: 50px;
  padding: 0;
  height: 100%;
  background-color: transparent;
  color: #fff;

  .el-step__head {
    display: none;
  }

  .el-step__title.is-process {
    color: #fff;
    font-weight: normal;
  }
}

.steps-padding {
  padding: 0 450px !important;
}

.btn-group {
  display: flex;
  gap: 10px;
}

.btn-group-add {
  display: flex;
  margin-left: auto;
}

/* ========== 主内容区 - 左中右面板垂直居中 ========== */
.main-wrapper {
  min-height: 100%;
  display: flex;
  align-items: center; /* 关键：左/中/右 三大模块垂直居中 */
  justify-content: center; /* 水平也居中，适配小屏幕 */
  padding: 0 20px;
  gap: 150px;
  flex: 1; /* 占满剩余高度，辅助垂直居中 */
  font-size: 14px;
  position: relative; /* 为Canvas定位提供参考 */
}

/* 左侧场景区 - 内部居中 */
.left-scene-panel {
  width: 300px;
  display: flex;
  flex-direction: column;
  align-items: center;
  z-index: 2;
}

.scene-tip {
  color: #CED4DA;
  margin-bottom: 15px;
  text-align: center;
}

.scene-card {
  background-color: #FFFFFF;
  color: #333333;
  border-radius: 6px;
  padding: 15px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  line-height: 1.5;
  width: 100%;
  min-height: 42px;
  position: relative;
}

.scene-name {
  text-align: left;
  white-space: normal;
  word-break: break-all;
  width: 100%;
}

/* ========== 思维导图样式 + 内部节点居中（连线无错位） ========== */
.mind-map-main {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 20px;
  border-radius: 12px;
  position: relative; /* 为Canvas定位提供参考 */
}

/* Canvas样式 */
.connections-canvas {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none; /* 允许点击事件穿透到下层元素 */
  z-index: 1; /* 确保Canvas在节点之下 */
}

/* 单个步骤父子节点组 - 核心居中 */
.map-node-group {
  display: flex;
  align-items: center; /* 修改为顶部对齐，更符合XMind风格 */
  position: relative;
  transition: all 0.3s ease;
  z-index: 2; /* 确保节点在Canvas之上 */
}

.parent-node {
  width: 250px;
  background-color: #FFFFFF;
  color: #333333;
  border-radius: 8px;
  padding: 15px 20px;
  font-weight: 500;
  position: relative;
  box-shadow: 0 4px 12px rgba(52, 152, 219, 0.3);
  transition: all 0.3s ease;
  border: 1px solid rgba(255, 255, 255, 0.1);
}

.icon-add {
  color: #007BFF;
  font-size: 16px;
  font-weight: bold;
  cursor: pointer;
  position: absolute;
  top: 50%;
  right: 2px;
  transform: translateY(-50%);
}

.icon-gear {
  color: #007BFF;
  position: absolute;
  top: 2px;
  right: 3px;
  cursor: pointer;
  font-size: 16px;
  font-weight: bold;
}

.icon-gear-center {
  color: #007BFF;
  position: absolute;
  top: 50%;
  right: 2px;
  transform: translateY(-50%);
  cursor: pointer;
  font-size: 16px;
  font-weight: bold;
}

.icon-dot {
  color: #ff4949;
  position: absolute;
  bottom: 2px;
  right: 3px;
  cursor: pointer;
  font-size: 16px;
  font-weight: bold;
}

.icon-center {
  color: #ff4949;
  top: 50%;
  right: 3px;
  transform: translateY(-50%);
  position: absolute;
  cursor: pointer;
  font-size: 16px;
  font-weight: bold;
}

.step-name {
  display: block;
  width: 100%;
}

.step-name-input {
  width: 100%;

  ::v-deep .el-textarea__inner {
    padding: 0;
    line-height: 1.5;
    border: none;
    box-shadow: none;
    resize: none;
    font-family: inherit;
    font-size: inherit;
    color: inherit;
    background-color: transparent;
  }
}

/* 子节点列表 + CSS连线（适配居中后的位置，无偏移） */
.child-node-list {
  margin-left: 150px;
  display: flex;
  flex-direction: column;
  gap: 0;
  position: relative;
  padding-top: 8px;
}

/* 子节点样式 + 子→主连线 */
.child-node {
  background-color: #FFFFFF;
  color: #333333;
  border-radius: 8px;
  padding: 12px 18px;
  position: relative;
  min-width: 300px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

.child-node-container {
  display: flex;
  align-items: center;
  gap: 150px;
  margin-bottom: 10px;
  position: relative;
}

.score-node {
  background-color: #1A3A4A;
  border-radius: 8px;
  padding: 5px 8px;
  min-width: 160px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.1);
  position: relative;
}

.score-node {
  margin-top: 5px;
}

/* 评分区 - 垂直居中 */
.score-title {
  color: #CED4DA;
  font-size: 12px;
  display: flex;
  justify-content: space-between;
  align-items: center;

  ::v-deep .el-input-number {
    width: 40px;
    margin-left: auto;

    .el-input__inner {
      height: 20px;
      padding: 0 5px;
    }
  }
}

/* 适配度标题 */
.adaptability-title {
  display: inline-block;
  height: 28px;
  width: 100%;
  color: #fff;
  font-size: 13px;
  line-height: 28px;
  text-align: center;
}

.adaptability-bgc {
  background: linear-gradient(135deg, #3498db, #2980b9);
}

/* 抽屉中的选择项样式 */
.selection-container {
  padding: 20px;
  padding-bottom: 80px;
  position: absolute;
  top: 50px;
  bottom: 70px;
  left: 0;
  right: 0;
  overflow-y: auto;
}

.selection-item {
  margin-bottom: 25px;
}

.selection-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 15px;
  color: #333;
}

/* 抽屉底部按钮样式 */
.drawer-footer {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  padding: 20px;
  background-color: #fff;
  border-top: 1px solid #eee;
  box-shadow: 0 -2px 10px rgba(0, 0, 0, 0.05); /* 添加轻微阴影效果 */
}

/* 星级评分样式 */
.star-rating {
  color: #F59A23;
  font-size: 14px;
  margin-left: 8px;
}

::v-deep .el-checkbox,
::v-deep .el-radio {
  display: block;
  margin-bottom: 12px;
  margin-right: 0;
}

::v-deep .el-checkbox:last-child,
::v-deep .el-radio:last-child {
  margin-bottom: 0;
}

::v-deep .form-container {
  padding: 10px 30px;

  .el-form--label-top .el-form-item {
    margin-bottom: 10px !important;
  }

  .el-form--label-top .el-form-item__label {
    color: #fff;
    padding: 0 !important;
  }

  .el-radio {
    color: #fff;
  }

  .el-upload--picture-card {
    background-color: transparent;
  }
}
</style>
