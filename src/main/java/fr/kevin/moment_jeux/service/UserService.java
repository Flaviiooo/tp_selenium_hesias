package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.DTO.RegisterDTO;
import fr.kevin.moment_jeux.entity.Gamer;
import fr.kevin.moment_jeux.entity.Moderator;
import fr.kevin.moment_jeux.entity.User;
import fr.kevin.moment_jeux.repository.UserRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOFindByIdInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService implements
        DAOFindByIdInterface<User>,
        UserDetailsService
{

    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }

    public User findByNickname(String nickname) {
        return userRepository.findByNickname(nickname)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    /**
     * Connexion avec le pseudo OU l'adresse email.
     * Le nom retenu pour la session reste toujours le pseudo : le reste de l'application
     * retrouve l'utilisateur connecté via principal.getName() -> findByNickname().
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByNickname(username)
                .or(() -> userRepository.findByEmail(username))
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                user.getNickname(),
                user.getPassword(),
                userGrantedAuthority(user)
        );
    }

    private List<GrantedAuthority> userGrantedAuthority(User user) {
        if (user instanceof Moderator) {
            return List.of(new SimpleGrantedAuthority("ROLE_MODERATOR"));
        }
        return List.of(new SimpleGrantedAuthority("ROLE_GAMER"));
    }

    public User findByUuid(String uuid) {
        return userRepository.findByUuid(uuid)
                .orElseThrow(EntityNotFoundException::new);
    }

    /**
     * Inscrit un joueur, sauf si l'un de ses identifiants de connexion est déjà utilisé.
     * Le pseudo et l'email servent tous deux à se connecter : on refuse aussi un pseudo égal
     * à l'email d'un autre compte (et inversement), sinon la connexion deviendrait ambiguë.
     * Dans ce cas rien n'est créé, sans le signaler : le contrôleur affiche le même message
     * pour ne pas révéler quels comptes existent déjà.
     */
    public void registerGamer(RegisterDTO registerDto) {
        String nickname = registerDto.getNickname();
        String email = registerDto.getEmail();
        if (userRepository.existsByNickname(nickname)
            || userRepository.existsByEmail(email)
            || userRepository.existsByEmail(nickname)
            || userRepository.existsByNickname(email)
        ) {
            return;
        }
        createGamer(registerDto);
    }

    public Gamer createGamer(RegisterDTO registerDto) {
        Gamer gamer = new Gamer();
        gamer.setEmail(registerDto.getEmail());
        gamer.setNickname(registerDto.getNickname());
        gamer.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        gamer.setBirthAt(LocalDate.parse(registerDto.getBirthedAt(), formatter));
        return userRepository.saveAndFlush(gamer);
    }
}
