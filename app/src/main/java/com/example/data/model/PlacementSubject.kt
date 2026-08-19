package com.example.data.model

data class PlacementSubject(
    val id: String,
    val title: String,
    val subtitle: String,
    val domain: String,
    val targetHoursPerWeek: Int,
    val iconName: String,
    val topics: List<String>
)

object PlacementSubjectsData {
    val ALL_SUBJECTS = listOf(
        PlacementSubject(
            id = "java_spring",
            title = "Java / Spring Boot",
            subtitle = "Microservices, Core Java, Backend",
            domain = "Backend & Frameworks",
            targetHoursPerWeek = 8,
            iconName = "Code",
            topics = listOf(
                "Core Java: Collections & Streams API",
                "Multithreading & Concurrency (ExecutorService, synchronized)",
                "Spring Boot: REST APIs & Annotations (@RestController, @Service)",
                "Spring Security & JWT Authentication",
                "Spring Data JPA & Hibernate Mapping",
                "Microservices: Service Discovery, Feign Client & Gateway"
            )
        ),
        PlacementSubject(
            id = "dsa",
            title = "DSA",
            subtitle = "Data Structures & Algorithms, Problem Solving",
            domain = "Core Problem Solving",
            targetHoursPerWeek = 12,
            iconName = "AccountTree",
            topics = listOf(
                "Arrays, Strings & Two Pointers / Sliding Window",
                "Linked Lists, Stacks & Queues (Monotonic Stack)",
                "Binary Trees, BST & Tree Traversals",
                "Graphs: BFS, DFS, Dijkstra, Topo Sort",
                "Dynamic Programming (1D, 2D, Knapsack, LIS, LCS)",
                "Greedy & Binary Search on Answer"
            )
        ),
        PlacementSubject(
            id = "dbms",
            title = "DBMS",
            subtitle = "SQL, Normalization, ACID, Indexing",
            domain = "Data & Storage",
            targetHoursPerWeek = 5,
            iconName = "Storage",
            topics = listOf(
                "Complex SQL Queries (Joins, Subqueries, Window Functions)",
                "ACID Properties & Transaction Isolation Levels",
                "Database Normalization (1NF, 2NF, 3NF, BCNF)",
                "Indexing (B-Tree, Hash Index, Clustered vs Non-Clustered)",
                "Deadlocks & Concurrency Control"
            )
        ),
        PlacementSubject(
            id = "oop",
            title = "OOP",
            subtitle = "Object-Oriented Programming, Design Patterns",
            domain = "System Architecture",
            targetHoursPerWeek = 4,
            iconName = "Layers",
            topics = listOf(
                "4 Pillars: Encapsulation, Inheritance, Polymorphism, Abstraction",
                "SOLID Principles with Code Examples",
                "Creational Patterns: Singleton, Factory, Builder",
                "Structural Patterns: Adapter, Decorator, Facade",
                "Behavioral Patterns: Strategy, Observer"
            )
        ),
        PlacementSubject(
            id = "aptitude",
            title = "Aptitude",
            subtitle = "Quantitative & Logical Reasoning",
            domain = "Screening Rounds",
            targetHoursPerWeek = 4,
            iconName = "Calculate",
            topics = listOf(
                "Quantitative: Percentages, Profit & Loss, Ratio & Proportion",
                "Time, Speed & Distance / Time & Work",
                "Logical: Seating Arrangements & Blood Relations",
                "Syllogisms & Data Sufficiency",
                "Puzzles & Pattern Recognition"
            )
        ),
        PlacementSubject(
            id = "english",
            title = "English Communication",
            subtitle = "Reading & Interview Prep",
            domain = "Soft Skills & HR",
            targetHoursPerWeek = 3,
            iconName = "RecordVoiceOver",
            topics = listOf(
                "Self-Introduction & Elevator Pitch (60s / 2min)",
                "STAR Technique for Behavioral Interview Questions",
                "Technical Project Explanation & Architecture Walkthrough",
                "Reading Comprehension & Grammar Correction",
                "Mock HR & Managerial Rounds Q&A"
            )
        ),
        PlacementSubject(
            id = "coding",
            title = "Coding",
            subtitle = "Live Practice & Problem Solving",
            domain = "Online Assessment (OA)",
            targetHoursPerWeek = 7,
            iconName = "Terminal",
            topics = listOf(
                "Live Timed Practice (LeetCode / Codeforces)",
                "Company-Specific OA Patterns (Amazon, TCS, Infosys, Cisco)",
                "Fast I/O & Clean Code Formatting",
                "Edge Case Handling & Time Complexity Optimization",
                "Debugging & Dry Running Under Pressure"
            )
        )
    )
}
