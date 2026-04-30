package com.example.usuario.service;

import com.example.usuario.entity.Usuario;
import com.example.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Page<Usuario> listarUsuarios(Pageable pageable) {
        return usuarioRepository.findAll(pageable);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public Usuario crearUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizarUsuario(Long id, Usuario usuario) {
        Usuario existente = usuarioRepository.findById(id).orElseThrow();
        existente.setNombre(usuario.getNombre());
        existente.setEmail(usuario.getEmail());
        existente.setEdad(usuario.getEdad());
        return usuarioRepository.save(existente);
    }

    public Usuario actualizarParcial(Long id, Map<String, Object> cambios) {
        Usuario existente = usuarioRepository.findById(id).orElseThrow();
        if (cambios.containsKey("nombre")) {
            existente.setNombre((String) cambios.get("nombre"));
        }
        if (cambios.containsKey("email")) {
            existente.setEmail((String) cambios.get("email"));
        }
        if (cambios.containsKey("edad")) {
            existente.setEdad((Integer) cambios.get("edad"));
        }
        return usuarioRepository.save(existente);
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}
