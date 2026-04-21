<script setup>
import { onMounted, reactive, ref } from "vue";
import { createCar, deleteCar, getCars, updateCar } from "./api";

const cars = ref([]);
const loading = ref(false);
const error = ref("");
const isEditing = ref(false);
const editingId = ref(null);

let abortController = null;
let currentRequestId = 0;

const filters = reactive({
  keyword: "",
  status: ""
});

const form = reactive({
  brand: "",
  model: "",
  year: "",
  plateNumber: "",
  status: "可用"
});

async function loadCars() {
  currentRequestId++;
  const requestId = currentRequestId;

  if (abortController) {
    abortController.abort();
  }

  abortController = new AbortController();
  const signal = abortController.signal;

  loading.value = true;
  error.value = "";
  
  try {
    const result = await getCars(filters.keyword, filters.status, signal);
    
    if (requestId !== currentRequestId) {
      return;
    }
    
    cars.value = result;
  } catch (e) {
    if (e.name === "AbortError") {
      return;
    }
    
    if (requestId !== currentRequestId) {
      return;
    }
    
    error.value = e.message;
  } finally {
    if (requestId === currentRequestId) {
      loading.value = false;
    }
  }
}

function resetFilters() {
  filters.keyword = "";
  filters.status = "";
  loadCars();
}

function resetForm() {
  form.brand = "";
  form.model = "";
  form.year = "";
  form.plateNumber = "";
  form.status = "可用";
  isEditing.value = false;
  editingId.value = null;
}

function fillForm(car) {
  form.brand = car.brand;
  form.model = car.model;
  form.year = car.year;
  form.plateNumber = car.plateNumber;
  form.status = car.status;
  isEditing.value = true;
  editingId.value = car.id;
}

async function submitForm() {
  const payload = {
    brand: form.brand.trim(),
    model: form.model.trim(),
    year: Number(form.year),
    plateNumber: form.plateNumber.trim(),
    status: form.status
  };

  try {
    if (isEditing.value) {
      await updateCar(editingId.value, payload);
    } else {
      await createCar(payload);
    }
    resetForm();
    await loadCars();
  } catch (e) {
    error.value = e.message;
  }
}

async function removeCar(id) {
  try {
    await deleteCar(id);
    await loadCars();
  } catch (e) {
    error.value = e.message;
  }
}

onMounted(loadCars);
</script>

<template>
  <main class="container">
    <h1>汽车管理系统</h1>
    <p class="desc">Vue3 + Spring Boot（内存存储，不使用数据库）</p>

    <section class="card">
      <h2>{{ isEditing ? "编辑车辆" : "新增车辆" }}</h2>
      <form class="form" @submit.prevent="submitForm">
        <input v-model="form.brand" placeholder="品牌（如 BMW）" required />
        <input v-model="form.model" placeholder="车型（如 X5）" required />
        <input v-model.number="form.year" type="number" min="1886" placeholder="年份" required />
        <input v-model="form.plateNumber" placeholder="车牌号" required />
        <select v-model="form.status" required>
          <option value="可用">可用</option>
          <option value="维修中">维修中</option>
          <option value="已停用">已停用</option>
        </select>
        <div class="actions">
          <button type="submit">{{ isEditing ? "保存修改" : "新增" }}</button>
          <button v-if="isEditing" type="button" class="secondary" @click="resetForm">取消</button>
        </div>
      </form>
    </section>

    <section class="card">
      <h2>车辆列表</h2>
      <div class="search-bar">
        <input 
          v-model="filters.keyword" 
          placeholder="搜索品牌/车型/车牌号..." 
          @keyup.enter="loadCars"
        />
        <select v-model="filters.status">
          <option value="">全部状态</option>
          <option value="可用">可用</option>
          <option value="维修中">维修中</option>
          <option value="已停用">已停用</option>
        </select>
        <button type="button" @click="loadCars">搜索</button>
        <button type="button" class="secondary" @click="resetFilters">重置</button>
      </div>
      <p v-if="loading">加载中...</p>
      <p v-if="error" class="error">{{ error }}</p>
      <table v-if="!loading && cars.length > 0">
        <thead>
          <tr>
            <th>ID</th>
            <th>品牌</th>
            <th>车型</th>
            <th>年份</th>
            <th>车牌号</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="car in cars" :key="car.id">
            <td>{{ car.id }}</td>
            <td>{{ car.brand }}</td>
            <td>{{ car.model }}</td>
            <td>{{ car.year }}</td>
            <td>{{ car.plateNumber }}</td>
            <td>{{ car.status }}</td>
            <td class="actions-cell">
              <button class="small" @click="fillForm(car)">编辑</button>
              <button class="small danger" @click="removeCar(car.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
      <p v-if="!loading && cars.length === 0">暂无车辆数据</p>
    </section>
  </main>
</template>
