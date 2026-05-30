package com.example.examen_2_moviles_2026_recv00.data.remote.interceptor

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

class MockInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val uri = chain.request().url.toUri().toString()
        val responseString = when {
            uri.endsWith("tickets") && chain.request().method == "GET" -> getTicketsJson()
            uri.endsWith("tickets") && chain.request().method == "POST" -> createTicketJson()
            uri.contains("priority") && chain.request().method == "PATCH" -> "{}"
            uri.contains("status") && chain.request().method == "PATCH" -> "{}"
            else -> "{}"
        }

        return Response.Builder()
            .code(if (chain.request().method == "POST") 201 else 200)
            .message("OK")
            .request(chain.request())
            .protocol(Protocol.HTTP_1_1)
            .body(responseString.toResponseBody("application/json".toMediaType()))
            .addHeader("content-type", "application/json")
            .build()
    }

    private fun getTicketsJson(): String = """
        [
            {
                "id": "1",
                "title": "Faltante láminas Holográficas Messi",
                "description": "Distribuidor Bogotá reporta agotamiento total de láminas especiales en 10 puntos de venta.",
                "priority": "HIGH",
                "status": "OPEN",
                "supplier": "Distribuidora Nacional",
                "category": "Inventario",
                "createdAt": "2026-05-30T09:00:00Z"
            },
            {
                "id": "2",
                "title": "Error impresión Álbum Tapa Dura",
                "description": "Lote 450 presenta error en la página 12, alineación incorrecta.",
                "priority": "MEDIUM",
                "status": "IN_PROGRESS",
                "supplier": "Imprenta Central",
                "category": "Calidad",
                "createdAt": "2026-05-30T08:30:00Z"
            },
            {
                "id": "3",
                "title": "Retraso camión ruta Sur",
                "description": "Vehículo placa ABC-123 varado en vía Cali. 500 kits de inicio afectados.",
                "priority": "HIGH",
                "status": "OPEN",
                "supplier": "Logística Express",
                "category": "Distribución",
                "createdAt": "2026-05-30T07:15:00Z"
            }
        ]
    """.trimIndent()

    private fun createTicketJson(): String = """
        {
            "id": "4",
            "title": "Nuevo Incidente",
            "description": "Descripción del incidente",
            "priority": "LOW",
            "status": "OPEN",
            "supplier": "Proveedor X",
            "category": "Otros",
            "createdAt": "2026-05-30T10:00:00Z"
        }
    """.trimIndent()
}
