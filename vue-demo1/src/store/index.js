import { createStore } from 'vuex'
import auth from './modules/auth'
import user from './modules/user'
import createPersistedState from 'vuex-persistedstate';

export default createStore({
    plugins: [
        createPersistedState({
            paths: ['auth.token'] // 只持久化 token
        })
    ],
    modules: {
        auth,
        user
    }
})