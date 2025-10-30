const state = {
    profile: null
}

const mutations = {
    SET_PROFILE(state, profile) {
        state.profile = profile
    }
}

const actions = {
    setProfile({ commit }, profile) {
        commit('SET_PROFILE', profile)
    }
}

const getters = {
    profile: state => state.profile
}

export default {
    namespaced: true,
    state,
    mutations,
    actions,
    getters
}