class Observer {
  update(message) {
    throw new Error('Observer.update must be implemented by subclasses.');
  }
}

module.exports = Observer;
