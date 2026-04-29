package com.example.pesquisakotlinandroid.data

import com.example.pesquisakotlinandroid.model.TaskEntity

object SampleData {
    fun tasks(): List<TaskEntity> = listOf(
        TaskEntity(1, "Estudar Bottom Navigation", "Entender troca de telas no app", true),
        TaskEntity(3, "Implementar RecyclerView", "Exibir lista de tarefas com adapter", true),
        TaskEntity(4, "Explicar ciclo de vida", "Mostrar logs de onCreate ate onDestroy", false),
        TaskEntity(5, "Preparar apresentacao", "Descrever como cada conceito foi aplicado", false)
    )
}
