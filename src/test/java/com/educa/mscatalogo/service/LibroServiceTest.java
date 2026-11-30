package com.educa.mscatalogo.service;

import com.educa.mscatalogo.exception.RecursoNoEncontradoException;
import com.educa.mscatalogo.model.Libro;
import com.educa.mscatalogo.repository.LibroRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibroServiceTest {

    @Mock
    private LibroRepository libroRepository;

    @Mock
    private CategoriaService categoriaService;

    @InjectMocks
    private LibroService libroService;

    @Test
    void buscarPorId_lanzaExcepcionSiElLibroNoExiste() {
        when(libroRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> libroService.buscarPorId(99L));
    }

    @Test
    void crear_lanzaExcepcionSiNoSeIndicaCategoria() {
        Libro libro = new Libro();
        assertThrows(IllegalArgumentException.class, () -> libroService.crear(libro));
    }
}