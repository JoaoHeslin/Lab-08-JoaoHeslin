package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.exceptions.InvalidDataException;
import br.ufpb.dcx.dsc.figurinhas.exceptions.ItemNotFoundException;
import br.ufpb.dcx.dsc.figurinhas.models.Photo;
import br.ufpb.dcx.dsc.figurinhas.models.User;
import br.ufpb.dcx.dsc.figurinhas.repository.PhotoRepository;
import br.ufpb.dcx.dsc.figurinhas.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PhotoRepository photoRepository;

    public UserService(
            UserRepository userRepository,
            PhotoRepository photoRepository) {
        this.userRepository = userRepository;
        this.photoRepository = photoRepository;
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public User getUser(Long userId) {
        if (userId == null) {
            throw new InvalidDataException("O ID do usuário não pode ser nulo");
        }

        return userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException(
                        "O usuário com ID " + userId + " não foi encontrado"));
    }

    public User createUser(User user) {
        if (user.getNome() == null || user.getNome().isEmpty()) {
            throw new InvalidDataException("O nome do usuário não pode ser nulo ou vazio");
        }

        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new InvalidDataException("O email do usuário não pode ser nulo ou vazio");
        }

        Photo photo = new Photo("www.exemplo.com/foto.png");
        photoRepository.save(photo);
        user.setPhoto(photo);

        return userRepository.save(user);
    }

    public User updateUser(Long userId, User u) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException(
                        "O usuário com ID " + userId + " não foi encontrado"));

        if (u.getNome() == null || u.getNome().isEmpty()) {
            throw new InvalidDataException("O nome do usuário não pode ser nulo ou vazio");
        }

        if (u.getEmail() == null || u.getEmail().isEmpty()) {
            throw new InvalidDataException("O email do usuário não pode ser nulo ou vazio");
        }

        user.setNome(u.getNome());
        user.setEmail(u.getEmail());

        return userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ItemNotFoundException(
                        "O usuário com ID " + userId + " não foi encontrado"));

        userRepository.delete(user);
    }
}
