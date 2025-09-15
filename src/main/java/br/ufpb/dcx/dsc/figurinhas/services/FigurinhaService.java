package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.exceptions.InvalidDataException;
import br.ufpb.dcx.dsc.figurinhas.exceptions.ItemNotFoundException;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.repository.FigurinhaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FigurinhaService {

    private final FigurinhaRepository figurinhaRepository;

    public FigurinhaService(FigurinhaRepository figurinhaRepository) {
        this.figurinhaRepository = figurinhaRepository;
    }

    public Figurinha getFigurinha(Long id) {
        return figurinhaRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("A figurinha com ID " + id + " não foi encontrada"));
    }

    public List<Figurinha> listFigurinhas() {
        return figurinhaRepository.findAll();
    }

    public Figurinha saveFigurinha(Figurinha f) {
        if (f == null) {
            throw new InvalidDataException("A figurinha não pode ser nula");
        }
        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new InvalidDataException("O nome da figurinha não pode ser nulo ou vazio");
        }
        if (f.getSelecao() == null || f.getSelecao().isBlank()) {
            throw new InvalidDataException("A seleção da figurinha não pode ser nula ou vazia");
        }

        return figurinhaRepository.save(f);
    }

    public void deleteFigurinha(Long id) {
        Figurinha figurinha = figurinhaRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("A figurinha com ID " + id + " não foi encontrada"));

        figurinhaRepository.delete(figurinha);
    }

    public Figurinha updateFigurinha(Long id, Figurinha f) {
        if (f == null) {
            throw new InvalidDataException("A figurinha não pode ser nula");
        }
        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new InvalidDataException("O nome da figurinha não pode ser nulo ou vazio");
        }
        if (f.getSelecao() == null || f.getSelecao().isBlank()) {
            throw new InvalidDataException("A seleção da figurinha não pode ser nula ou vazia");
        }

        Figurinha figurinha = figurinhaRepository.findById(id)
            .orElseThrow(() -> new ItemNotFoundException("A figurinha com ID " + id + " não foi encontrada"));

        figurinha.setNome(f.getNome());
        figurinha.setSelecao(f.getSelecao());

        return figurinhaRepository.save(figurinha);
    }
}
