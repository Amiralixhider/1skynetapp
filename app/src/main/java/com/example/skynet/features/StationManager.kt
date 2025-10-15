package com.example.skynet.features

object StationManager {
    private val stations = mutableMapOf<String,List<String>>() // name -> list of paths/uris
    fun addStation(name:String, items:List<String>) { stations[name]=items }
    fun getStation(name:String) = stations[name]
}
