# Assignment 2 – HeapSort Implementation (Student B)

This project is the implementation of **HeapSort** with performance analysis, developed as part of *Assignment 2* (Student B).  
The focus is on implementing an **in-place HeapSort** with **bottom-up heapify**, analyzing its complexity, and collecting performance metrics.  

---

## 🎯 Objectives
- Implement HeapSort as specified in the assignment requirements.  
- Track algorithm operations using a `PerformanceTracker`:  
  - Comparisons  
  - Swaps  
  - Array accesses  
- Evaluate algorithm efficiency through **unit testing** and **benchmarking**.  
- Report and analyze results in a structured document.  

---

## 📂 Project Structure
src/main/java
├── algorithms
│ └── HeapSort.java # HeapSort implementation
├── metrics
│ └── PerformanceTracker.java # Metrics collection
└── cli
├── Main.java # Simple demo runner
└── BenchmarkRunner.java # Benchmarking framework

src/test/java
└── algorithms
└── HeapSortTest.java # JUnit 5 tests

---

## ⚙️ Requirements
- **Java 17+**
- **Maven 3.8+**

---

## 🛠️ Build & Run

### Compile
```bash
mvn clean package

📊 Benchmarking

The BenchmarkRunner evaluates HeapSort on arrays of configurable size and distribution:

Random

Sorted

Reversed

Metrics collected:

Average runtime (ms)

Comparisons

Swaps

Array accesses

Example Output
HeapSort n=10000 runs=5 avgTimeMs=4.215 comparisons=236456, swaps=9998, arrayAccesses=108763
HeapSort n=10000 runs=5 avgTimeMs=4.215 comparisons=236456, swaps=9998, arrayAccesses=108763

 Summary

Implemented HeapSort using bottom-up heap construction.

Built a metrics framework (PerformanceTracker) for empirical analysis.

Verified correctness with JUnit tests.

Measured efficiency with a benchmark runner.

Documented results in the report.

This project demonstrates both theoretical understanding and practical implementation of a fundamental sorting algorithm.

For n = 10000, runs = 5, random input:
HeapSort n=10000 runs=5 avgTimeMs=4.215 comparisons=236456, swaps=9998, arrayAccesses=108763
