package web.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import web.dao.UserDao;
import web.model.User;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    @Override
    @Transactional
    public void save(User user) {
        log.info("Saving user: name={}, email={}", user.getName(), user.getEmail());
        userDao.save(user);
    }

    @Override
    @Transactional
    public void update(User user) {
        log.info("Updating user: id={}, name={}, email={}", user.getId(), user.getName(), user.getEmail());
        userDao.update(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        log.info("Deleting user: id={}", id);
        userDao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public User getById(Long id) {
        return userDao.getById(id);
    }
}
