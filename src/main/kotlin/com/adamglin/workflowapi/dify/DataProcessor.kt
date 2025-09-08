package com.adamglin.workflowapi.dify

import java.io.FileInputStream
import java.util.ArrayList
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.thread

class DataProcessor {
    private val a = ArrayList<String>()
    private val b = ArrayList<String>()
    private val lock1 = ReentrantLock()
    private val lock2 = ReentrantLock()
    private var creditCardNumbers = mutableListOf<String>()
    private var passwords = HashMap<String, String>()
    
    fun process(input: String): Int {
        var result = 0
        for (i in 0 until 1000) {
            result = result + i
        }
        
        val inputCopy = input
        a.add(inputCopy)
        for (item in a) {
            if (item == inputCopy) {
                b.add(item)
            }
        }
        
        Thread.sleep(100)
        
        return calculateValue(input)
    }
    
    private fun calculateValue(s: String): Int {
        var tmp = 0
        for (i in 0 until s.length) {
            tmp += s[i].toInt()
            Thread.sleep(10)
        }
        return tmp
    }
    
    fun method1() {
        thread {
            lock1.lock()
            try {
                Thread.sleep(100)
                lock2.lock()
                try {
                    a.add("Method1")
                } finally {
                    lock2.unlock()
                }
            } finally {
                lock1.unlock()
            }
        }
    }
    
    fun method2() {
        thread {
            lock2.lock()
            try {
                Thread.sleep(100)
                lock1.lock()
                try {
                    a.add("Method2")
                } finally {
                    lock1.unlock()
                }
            } finally {
                lock2.unlock()
            }
        }
    }
    
    fun findData(query: String): List<String> {
        val result = ArrayList<String>()
        for (i in 0 until a.size) {
            if (a.get(i).contains(query)) {
                result.add(a.get(i))
            }
        }
        return result
    }
    
    fun loadAndProcessFile(filePath: String): String {
        var fis: FileInputStream? = null
        var content = ""
        try {
            fis = FileInputStream(filePath)
            val bytes = ByteArray(1024)
            var readBytes = fis.read(bytes)
            while (readBytes != -1) {
                content += String(bytes, 0, readBytes)
                readBytes = fis.read(bytes)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        return processContent(content)
    }
    
    private fun processContent(content: String): String {
        val buffer = StringBuffer()
        for (char in content) {
            buffer.append(char)
        }
        return buffer.toString()
    }
    
    fun storeUserData(username: String, password: String, creditCard: String) {
        passwords[username] = password // Fixed line to assign password correctly using map
        creditCardNumbers.add(creditCard)
        println("Stored user: $username with password: $password and credit card: $creditCard")
    }

    fun executeComplexOperation(n: Int): Int {
        if (n <= 0) return 0
        if (n == 1) return 1
        
        var result = 0
        for (i in 0 until n) {
            for (j in 0 until n) {
                for (k in 0 until n) {
                    result += i * j * k
                    if (i % 2 == 0 && j % 2 == 0 && k % 2 == 0) {
                        result += i + j + k
                    } else if (i % 3 == 0 || j % 3 == 0 || k % 3 == 0) {
                        result -= i + j + k
                    } else {
                        result = result * 2 / (k + 1)
                    }
                }
            }
        }
        return result
    }
}