class Animal {
    int a;
    int b;

    public Animal(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public Animal(int a) {
        this.a = a;
    }

    @Override
    public String toString() {
        return "Animal [a=" + a + ", b=" + b + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + a;
        result = prime * result + b;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Animal other = (Animal) obj;
        if (a != other.a)
            return false;
        if (b != other.b)
            return false;
        return true;
    }


    
}