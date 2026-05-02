# JVM Report – MediTrack Project

## 1. Class Loader

The Class Loader loads `.class` files into memory.

### Types:

* Bootstrap ClassLoader → loads core Java classes
* Extension ClassLoader → loads libraries
* Application ClassLoader → loads project classes

---

## 2. Runtime Data Areas

### Heap

* Stores objects (Patient, Doctor, Appointment)
* Shared across threads

### Stack

* Stores method calls and local variables
* Each thread has its own stack

### Method Area

* Stores class metadata and static variables

### PC Register

* Stores current instruction of executing thread

---

## 3. Execution Engine

Executes bytecode using:

* Interpreter (line-by-line execution)
* JIT Compiler (converts to native code)

---

## 4. JIT Compiler vs Interpreter

| Feature      | Interpreter  | JIT      |
| ------------ | ------------ | -------- |
| Speed        | Slow         | Fast     |
| Execution    | Line-by-line | Compiled |
| Optimization | None         | High     |

---

## 5. Write Once Run Anywhere (WORA)

Java code is compiled into bytecode.

This bytecode runs on JVM, not OS.

Hence:

* Same program runs on Windows, Linux, Mac
* No recompilation needed

---

## Conclusion

JVM provides:

* Platform independence
* Memory management
* Security
* Performance optimization
