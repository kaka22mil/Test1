<template>
  <div class="department-list">
    <div class="header">
      <h2>部门管理</h2>
    </div>

    <div class="search-bar">
      <el-input
          v-model="searchForm.name"
          placeholder="请输入部门名称"
          style="width: 300px"
          clearable
          @clear="handleSearch"
      />
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button type="success" @click="showCreateDialog" style="margin-left: auto">新增部门</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="部门名称" />
      <el-table-column prop="parentId" label="上级部门ID" />
      <el-table-column prop="managerId" label="负责人ID" />
      <el-table-column prop="status" label="状态">
        <template #default="{ row }">
          <el-tag :type="row.status ? 'success' : 'danger'">
            {{ row.status ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" v-if="isAdmin">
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

    <department-form
        v-model="dialogVisible"
        :department="currentDepartment"
        :mode="dialogMode"
        @submit="handleSubmit"
    />
  </div>
</template>

<script>
import { ref, computed,onMounted } from 'vue'
import { getDepartments, createDepartment, updateDepartment, deleteDepartment } from '@/api/department'
import DepartmentForm from '@/components/DepartmentForm.vue'
import { useStore } from 'vuex'
import { ElMessage, ElMessageBox } from 'element-plus'

export default {
  components: { DepartmentForm },
  setup() {
    const store = useStore()
    const tableData = ref([])
    const dialogVisible = ref(false)
    const dialogMode = ref('create')
    const currentDepartment = ref({})

    const searchForm = ref({
      name: ''
    })

    const pagination = ref({
      page: 1,
      size: 10,
      total: 0
    })

    const isAdmin = computed(() => store.getters['auth/isAdmin'])

    const fetchDepartments = async () => {
      try {
        const params = {
          page: pagination.value.page,
          size: pagination.value.size,
          name: searchForm.value.name
        }

        const response = await getDepartments(params)
        tableData.value = response.data
        pagination.value.total = response.total
      } catch (error) {
        console.error('获取部门列表失败', error)
        ElMessage.error('获取部门列表失败')
      }
    }

    const handleSearch = () => {
      pagination.value.page = 1
      fetchDepartments()
    }

    const handleSizeChange = (size) => {
      pagination.value.size = size
      fetchDepartments()
    }

    const handleCurrentChange = (page) => {
      pagination.value.page = page
      fetchDepartments()
    }

    const showCreateDialog = () => {
      currentDepartment.value = {}
      dialogMode.value = 'create'
      dialogVisible.value = true
    }

    const handleEdit = (department) => {
      currentDepartment.value = { ...department }
      dialogMode.value = 'edit'
      dialogVisible.value = true
    }

    const handleSubmit = async (department) => {
      try {
        if (dialogMode.value === 'create') {
          await createDepartment(department)
          ElMessage.success('创建成功')
        } else {
          await updateDepartment(department.id, department)
          ElMessage.success('更新成功')
        }
        dialogVisible.value = false
        await fetchDepartments()
      } catch (error) {
        console.error('操作失败', error)
        ElMessage.error('操作失败')
      }
    }

    const handleDelete = async (id) => {
      try {
        await ElMessageBox.confirm('确定要删除该部门吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await deleteDepartment(id)
        ElMessage.success('删除成功')
        await fetchDepartments()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }

    onMounted(() => {
      fetchDepartments()
    })

    return {
      tableData,
      dialogVisible,
      dialogMode,
      currentDepartment,
      searchForm,
      pagination,
      isAdmin,
      showCreateDialog,
      handleEdit,
      handleSubmit,
      handleDelete,
      handleSearch,
      handleSizeChange,
      handleCurrentChange
    }
  }
}
</script>

<style scoped>
.department-list {
  padding: 20px;
  background: #fff;
  border-radius: 4px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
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