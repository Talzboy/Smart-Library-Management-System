const User = require('./User');

class Teacher extends User {
  constructor(id, name, email) {
    super(id, name, email);
  }

  getBorrowLimit() {
    return 5;
  }

  getUserType() {
    return 'Teacher';
  }
}

module.exports = Teacher;
