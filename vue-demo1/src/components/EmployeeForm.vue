<template>
  <el-dialog
      :model-value="modelValue"
      :title="mode === 'create' ? '新增员工' : '编辑员工'"
      width="600px"
      @update:modelValue="$emit('update:modelValue', $event)"
  >
    <el-form :model="form" label-width="100px" :rules="rules" ref="formRef">
      <el-form-item label="姓名" prop="name">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="性别">
        <el-radio-group v-model="form.gender">
          <el-radio :value="1">男</el-radio>
          <el-radio :value="0">女</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="生日">
        <el-date-picker
            v-model="form.birthday"
            type="date"
            placeholder="选择日期"
            value-format="YYYY-MM-DD"
        />
      </el-form-item>
      <el-form-item label="身份证号">
        <el-input v-model="form.idCard" />
      </el-form-item>
      <el-form-item label="手机号" prop="phone">
        <el-input v-model="form.phone" />
      </el-form-item>
      <el-form-item label="邮箱">
        <el-input v-model="form.email" />
      </el-form-item>
      <el-form-item label="地址">
        <el-input v-model="form.address" />
      </el-form-item>
      <el-form-item label="学历">
        <el-input v-model="form.education" />
      </el-form-item>
      <el-form-item label="部门ID" prop="departmentId">
        <el-input-number v-model="form.departmentId" />
      </el-form-item>
      <el-form-item label="职位">
        <el-input v-model="form.position" />
      </el-form-item>
      <el-form-item label="入职日期">
        <el-date-picker
            v-model="form.hireDate"
            type="date"
            placeholder="选择日期"
            value-format="YYYY-MM-DD"
        />
      </el-form-item>
      <el-form-item label="状态">
        <el-switch
            v-model="form.status"
            active-text="在职"
            inactive-text="离职"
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
import { ElMessage } from 'element-plus'

export default {
  props: {
    modelValue: Boolean,
    employee: Object,
    mode: String
  },
  emits: ['update:modelValue', 'submit'],
  setup(props, { emit }) {
    const form = ref({
      name: '',
      gender: 1,
      birthday: null,
      idCard: '',
      phone: '',
      email: '',
      address: '',
      education: '',
      departmentId: null,
      position: '',
      hireDate: null,
      status: true
    })

    const formRef = ref(null)

    const rules = {
      name: [
        { required: true, message: '请输入员工姓名', trigger: 'blur' },
        { min: 2, max: 50, message: '长度在2到50个字符', trigger: 'blur' }
      ],
      phone: [
        { required: true, message: '请输入手机号', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
      ],
      departmentId: [
        { required: true, message: '请选择部门', trigger: 'blur' }
      ]
    }

    watch(() => props.employee, (val) => {
      if (val) {
        form.value = { ...val }
      } else {
        form.value = {
          name: '',
          gender: 1,
          birthday: null,
          idCard: '',
          phone: '',
          email: '',
          address: '',
          education: '',
          departmentId: null,
          position: '',
          hireDate: null,
          status: true
        }
      }
    }, { immediate: true })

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
      formRef,
      rules,
      handleSubmit
    }
  }
}
</script>