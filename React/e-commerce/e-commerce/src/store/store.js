
import{configureStore} from "@reduxjs/toolkit"
import { dummuDataApi } from "../apis/dummyDataApi"


export const store = configureStore ({
    reducer :{
        // counter: counterStore,
        [dummuDataApi.reducerPath] : dummuDataApi.reducer
    },
    middleware : (getDefaultMiddleware) =>
        getDefaultMiddleware().concat(dummuDataApi.middleware)
})

export default store;