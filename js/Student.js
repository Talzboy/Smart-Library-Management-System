const User = require('./User');

class Student extends User {
  constructor(id, name, email) {
    super(id, name, email);
  }

  getBorrowLimit() {
    return 3;
  }

  getUserType() {
    return 'Student';
  }
}

module.exports = Student;
