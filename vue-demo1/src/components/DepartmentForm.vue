<template>
  <el-dialog
      :model-value="modelValue"
      :title="mode === 'create' ? '新增部门' : '编辑部门'"
      width="500px"
      @update:modelValue="$emit('update:modelValue', $event)"
  >
    <el-form :model="form" label-width="100px" :rules="rules" ref="formRef">
      <el-form-item label="部门名称" prop="name">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="上级部门">
        <el-select v-model="form.parentId" placeholder="请选择上级部门">
          <el-option label="无上级部门" :value="0" />
          <el-option
              v-for="dept in departmentOptions"
              :key="dept.id"
              :label="dept.name"
              :value="dept.id"
              :disabled="dept.id === form.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="负责人ID">
        <el-input-number v-model="form.managerId" />
      </el-form-item>
      <el-form-item label="排序号">
        <el-input-number v-model="form.orderNum" />
      </el-form-item>
      <el-form-item label="状态">
        <el-switch
            v-model="form.status"
            active-text="启用"
            inactive-text="禁用"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="$emit('update:modelValue', false)">取消</el-button>
      <el-button type="primary" @click="handleSubmit">确定</el-button>
    </template>
  </el-dialog>
</template>

<script>
import { ref, watch } from 'vue'
import { getDepartments } from '@/api/department'
import { ElMessage } from 'element-plus'

export default {
  props: {
    modelValue: Boolean,
    department: Object,
    mode: String
  },
  emits: ['update:modelValue', 'submit'],
  setup(props, { emit }) {
    const form = ref({
      name: '',
      parentId: 0,
      managerId: null,
      orderNum: 0,
      status: true
    })

    const departmentOptions = ref([])
    const formRef = ref(null)

    const rules = {
      name: [
        { required: true, message: '请输入部门名称', trigger: 'blur' },
        { min: 2, max: 50, message: '长度在2到50个字符', trigger: 'blur' }
      ]
    }

    watch(() => props.department, (val) => {
      if (val) {
        form.value = { ...val }
      } else {
        form.value = {
          name: '',
          parentId: 0,
          managerId: null,
          orderNum: 0,
          status: true
        }
      }
    }, { immediate: true })

    const fetchDepartments = async () => {
      try {
        const response = await getDepartments({ page: 1, size: 1000 })
        departmentOptions.value = response.data
      } catch (error) {
        console.error('获取部门列表失败', error)
      }
    }

    fetchDepartments()

    const handleSubmit = async () => {
      try {
        await formRef.value.validate()
        emit('submit', form.value)
      } catch (error) {
        ElMessage.error('请填写完整信息')
      }
    }

    return {
      form,
      departmentOptions,
      formRef,
      rules,
      handleSubmit
    }
  }
}
</script>