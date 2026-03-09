package com.alura.forohub.controller;

import com.alura.forohub.domain.curso.CursoRepository;
import com.alura.forohub.domain.topico.*;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import com.alura.forohub.infra.errors.ValidacionException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> registrarTopico(@RequestBody @Valid DatosRegistroTopico datosRegistroTopico,
                                                               UriComponentsBuilder uriComponentsBuilder) {
        
        if (topicoRepository.existsByTitulo(datosRegistroTopico.titulo())) {
            throw new ValidacionException("Ya existe un tópico con ese título");
        }
        
        if (topicoRepository.existsByMensaje(datosRegistroTopico.mensaje())) {
            throw new ValidacionException("Ya existe un tópico con ese mensaje");
        }

        Long idUsuario = datosRegistroTopico.idUsuario();
        Long idCurso = datosRegistroTopico.idCurso();
        
        if (idUsuario == null || idCurso == null) {
            throw new ValidacionException("ID de usuario y curso son obligatorios");
        }

        var autor = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ValidacionException("Usuario no encontrado"));
                
        var curso = cursoRepository.findById(idCurso)
                .orElseThrow(() -> new ValidacionException("Curso no encontrado"));

        var topico = new Topico(datosRegistroTopico.titulo(), datosRegistroTopico.mensaje(), autor, curso);
        topicoRepository.save(topico);

        var datosRespuesta = new DatosRespuestaTopico(topico);

        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(datosRespuesta);
    }

    @GetMapping
    public ResponseEntity<Page<DatosRespuestaTopico>> listarTopicos(@PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) @org.springframework.lang.NonNull Pageable paginacion) {
        return ResponseEntity.ok(topicoRepository.findAll(paginacion).map(DatosRespuestaTopico::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaTopico> detallarTopico(@PathVariable @org.springframework.lang.NonNull Long id) {
        var topico = topicoRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> actualizarTopico(@PathVariable @org.springframework.lang.NonNull Long id, @RequestBody @Valid DatosActualizarTopico datosActualizarTopico) {
        var optionalTopico = topicoRepository.findById(id);
        if (optionalTopico.isPresent()) {
            var topico = optionalTopico.get();
            
            // Regla de negocio: Verificar duplicados si el título o mensaje cambian
            if (!topico.getTitulo().equals(datosActualizarTopico.titulo()) && topicoRepository.existsByTitulo(datosActualizarTopico.titulo())) {
                throw new ValidacionException("Ya existe un tópico con ese título");
            }
            if (!topico.getMensaje().equals(datosActualizarTopico.mensaje()) && topicoRepository.existsByMensaje(datosActualizarTopico.mensaje())) {
                throw new ValidacionException("Ya existe un tópico con ese mensaje");
            }

            Long idUsuarioAct = datosActualizarTopico.idUsuario();
            Long idCursoAct = datosActualizarTopico.idCurso();
            
            if (idUsuarioAct == null || idCursoAct == null) {
                throw new ValidacionException("ID de usuario y curso son obligatorios");
            }

            var autor = usuarioRepository.findById(idUsuarioAct)
                    .orElseThrow(() -> new ValidacionException("Usuario no encontrado"));
            var curso = cursoRepository.findById(idCursoAct)
                    .orElseThrow(() -> new ValidacionException("Curso no encontrado"));

            topico.actualizarInformacion(datosActualizarTopico.titulo(), datosActualizarTopico.mensaje(), 
                    datosActualizarTopico.status(), autor, curso);
            
            return ResponseEntity.ok(new DatosRespuestaTopico(topico));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminarTopico(@PathVariable @org.springframework.lang.NonNull Long id) {
        var optionalTopico = topicoRepository.findById(id);
        if (optionalTopico.isPresent()) {
            topicoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
