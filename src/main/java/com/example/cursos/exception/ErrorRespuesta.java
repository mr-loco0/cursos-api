package com.example.cursos.exception;

import java.util.List;

/** Formato único de error que recibe el cliente: código HTTP, mensaje y detalles opcionales. */
public record ErrorRespuesta(int estado, String error, String mensaje, List<String> detalles) {
}
