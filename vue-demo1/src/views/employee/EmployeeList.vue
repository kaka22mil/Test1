<template>
  <div class="employee-list">
    <div class="header">
      <h2>员工管理</h2>
    </div>

    <div class="search-bar">
      <el-input
          v-model="searchForm.name"
          placeholder="请输入员工姓名"
          style="width: 300px"
          clearable
          @clear="handleSearch"
      />
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button type="success" v-if="hasEditPermission" @click="showCreateDialog" style="margin-left: auto">新增员工</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="姓名" />
      <el-table-column prop="gender" label="性别" width="80">
        <template #default="{ row }">
          {{ row.gender ? '男' : '女' }}
        </template>
      </el-table-column>
      <el-table-column prop="phone" label="手机号" width="120" />
      <el-table-column prop="departmentId" label="部门ID" width="100" />
      <el-table-column prop="position" label="职位" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status ? 'success' : 'danger'">
            {{ row.status ? '在职' : '离职' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" v-if="hasEditPermission">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination">
      <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
      />
    </div>

    <employee-form
        v-model="dialogVisible"
        :employee="currentEmployee"
        :mode="dialogMode"
        @submit="handleSubmit"
    />
  </div>
</template>

<script>
import { ref,computed, onMounted } from 'vue'
import { getEmployees, createEmployee, updateEmployee, deleteEmployee } from '@/api/employee'
import EmployeeForm from '@/components/EmployeeForm.vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useStore } from 'vuex'
export default {
  components: { EmployeeForm },
  setup() {
    const tableData = ref([])
    const dialogVisible = ref(false)
    const dialogMode = ref('create')
    const currentEmployee = ref({})
    const store = useStore()
    const searchForm = ref({
      name: ''
    })

    const pagination = ref({
      page: 1,
      size: 10,
      total: 0
    })
    const isAdmin = computed(() => store.getters['auth/isAdmin'])
    const isHr = computed(() => store.getters['auth/isHr'])

    // 判断是否有编辑权限
    const hasEditPermission = computed(() => isAdmin.value || isHr.value)
    const fetchEmployees = async () => {
      try {
        const params = {
          page: pagination.value.page,
          size: pagination.value.size,
          name: searchForm.value.name
        }

        const response = await getEmployees(params)
        tableData.value = response.data
        pagination.value.total = response.total
      } catch (error) {
        console.error('获取员工列表失败', error)
        ElMessage.error('获取员工列表失败')
      }
    }

    const handleSearch = () => {
      pagination.value.page = 1
      fetchEmployees()
    }

    const handleSizeChange = (size) => {
      pagination.value.size = size
      fetchEmployees()
    }

    const handleCurrentChange = (page) => {
      pagination.value.page = page
      fetchEmployees()
    }

    const showCreateDialog = () => {
      currentEmployee.value = {}
      dialogMode.value = 'create'
      dialogVisible.value = true
    }

    const handleEdit = (employee) => {
      currentEmployee.value = { ...employee }
      dialogMode.value = 'edit'
      dialogVisible.value = true
    }

    const handleSubmit = async (employee) => {
      try {
        if (dialogMode.value === 'create') {
          await createEmployee(employee)
          ElMessage.success('创建成功')
        } else {
          await updateEmployee(employee.id, employee)
          ElMessage.success('更新成功')
        }
        dialogVisible.value = false
        await fetchEmployees()
      } catch (error) {
        console.error('操作失败', error)
        ElMessage.error('操作失败')
      }
    }

    const handleDelete = async (id) => {
      try {
        await ElMessageBox.confirm('确定要删除该员工吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await deleteEmployee(id)
        ElMessage.success('删除成功')
        await fetchEmployees()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }

    onMounted(() => {
      fetchEmployees()
    })

    return {
      tableData,
      dialogVisible,
      dialogMode,
      currentEmployee,
      searchForm,
      pagination,
      showCreateDialog,
      handleEdit,
      handleSubmit,
      handleDelete,
      handleSearch,
      handleSizeChange,
      handleCurrentChange,
      hasEditPermission
    }
  }
}
</script>

<style scoped>
.employee-list {
  padding: 20px;
  background: #fff;
  border-radius: 4px;
}

.header {
  margin-bottom: 20px;
}

h2 {
  margin: 0;
}

.search-bar {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>