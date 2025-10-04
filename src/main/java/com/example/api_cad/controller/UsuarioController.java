package com.example.api_cad.controller;


import com.example.api_cad.model.Usuario;
import com.example.api_cad.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController
{

    private final UsuarioRepository usuariorepo;
    public UsuarioController(UsuarioRepository usuariorepo) {
        this.usuariorepo = usuariorepo;
    }

    /*List all*/
    @GetMapping
    public ResponseEntity<List<Usuario>> listar()
    {
        List<Usuario> usuarios = usuariorepo.findAll();
        if(usuarios.isEmpty())
        {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(usuarios);

    }

    /*List by id*/
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id)
    {
        Optional<Usuario> usuario = usuariorepo.findById(id);
        return usuario.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /*Create data*/

    @PostMapping
    public ResponseEntity<Usuario> criar(@RequestBody Usuario usuario)
    {
        if (usuario.getId() != null && usuariorepo.existsById(usuario.getId()))
        {
            return ResponseEntity.badRequest().build();
        }
        Usuario salvo = usuariorepo.save(usuario);
        return ResponseEntity.ok(salvo);
    }

    /*Att by id*/
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @RequestBody Usuario usuario){
        Optional<Usuario> existing = usuariorepo.findById(id);
        if(existing.isEmpty()) return ResponseEntity.notFound().build();
        usuario.setId(id);
        Usuario atualizado = usuariorepo.save(usuario);
        return ResponseEntity.ok(atualizado);
    }

    /*Delete by id*/
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if(!usuariorepo.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }
        usuariorepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

}
