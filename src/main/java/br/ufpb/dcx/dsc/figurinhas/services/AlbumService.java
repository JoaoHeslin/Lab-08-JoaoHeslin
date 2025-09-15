package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.exceptions.InvalidDataException;
import br.ufpb.dcx.dsc.figurinhas.exceptions.ItemNotFoundException;
import br.ufpb.dcx.dsc.figurinhas.models.Album;
import br.ufpb.dcx.dsc.figurinhas.models.User;
import br.ufpb.dcx.dsc.figurinhas.repository.AlbumRepository;
import br.ufpb.dcx.dsc.figurinhas.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final UserRepository userRepository;

    public AlbumService(AlbumRepository albumRepository, UserRepository userRepository) {
        this.albumRepository = albumRepository;
        this.userRepository = userRepository;
    }

    public Album getAlbum(Long id) {
        return albumRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("O álbum com ID " + id + " não foi encontrado"));
    }

    public List<Album> listAlbuns() {
        return albumRepository.findAll();
    }

    public Album saveAlbum(Album a, Long userId) {
        if (a == null) {
            throw new InvalidDataException("O álbum não pode ser nulo");
        }
        if (a.getNome() == null || a.getNome().isBlank()) {
            throw new InvalidDataException("O nome do álbum não pode ser nulo ou vazio");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ItemNotFoundException("O usuário com ID " + userId + " não foi encontrado"));

        a.setUser(user);
        return albumRepository.save(a);
    }

    public void deleteAlbum(Long id) {
        Album album = albumRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("O álbum com ID " + id + " não foi encontrado"));
        albumRepository.delete(album);
    }

    public Album updateAlbum(Long id, Album f) {
        if (f == null) {
            throw new InvalidDataException("O álbum não pode ser nulo");
        }
        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new InvalidDataException("O nome do álbum não pode ser nulo ou vazio");
        }

        Album album = albumRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("O álbum com ID " + id + " não foi encontrado"));

        album.setNome(f.getNome());
        return albumRepository.save(album);
    }
}
