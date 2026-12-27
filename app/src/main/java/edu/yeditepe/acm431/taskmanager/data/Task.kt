package edu.yeditepe.acm431.taskmanager.data

/**
 * PROVIDED MODEL – use this class as supplied.
 */
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
) {
    constructor(id: Int, isCompleted: Boolean) : this()
}
