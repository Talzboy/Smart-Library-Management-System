const Student = require('./Student');
const Teacher = require('./Teacher');

class UserFactory {
  static createUser(type, id, name, email) {
    if (!type) {
      throw new Error('User type is required.');
    }

    const normalizedType = type.trim().toLowerCase();

    if (normalizedType === 'student') {
      return new Student(id, name, email);
    }

    if (normalizedType === 'teacher') {
      return new Teacher(id, name, email);
    }

    throw new Error(`Unsupported user type: ${type}`);
  }
}

module.exports = UserFactory;
