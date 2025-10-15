package com.example.skynet.features

object MultiUserManager {
    private val users = mutableMapOf<String,String>()
    fun addUser(id:String, name:String) { users[id]=name }
    fun removeUser(id:String) { users.remove(id) }
}
