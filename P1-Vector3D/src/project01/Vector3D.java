// CS5004 Project1 Vector3D
// Jan 25 2024
// Vector3D.java
// Created and implemented by Siwen Wu
// for problems 5 & 9, I asked ChatGPT about the IllegalStateException
// and modified my code from "== 0" to "<1e-10" as a threshold to check if the magnitude of a vector is effectively zero.

package project01;

public class Vector3D {

    private final double x;
    private final double y;
    private final double z;

    /**
     * Constructs that takes in x, y, z components of the vector.
     * @param x The x-component of the vector.
     * @param y The y-component of the vector.
     * @param z The z-component of the vector.
     */
    public Vector3D(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     * Gets the x-component of this vector.
     * @return The x-component.
     */
    public double getX(){
        return this.x;
    }

    /**
     * Gets the y-component of this vector.
     * @return The y-component.
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the z-component of this vector.
     * @return The z-component.
     */
    public double getZ(){
        return this.z;
    }

    /**
     * Returns a string representation of this vector in the format "(x, y, z)".
     * Each component is rounded to two decimal places.
     * @return The string representation of this vector.
     */
    @Override
    public String toString(){
        return String.format("(%.2f, %.2f, %.2f)", this.x, this.y, this.z);
    }

    /**
     * Calculates and returns the magnitude of this vector.
     * @return The magnitude of the vector.
     */
    public double getMagnitude(){
        return Math.sqrt(Math.pow(this.x,2) + Math.pow(this.y,2) + Math.pow(this.z,2));
    }

    /**
     * Normalizes this vector and returns the normalized vector.
     * Throws an IllegalStateException if the vector is a zero vector.
     * @return The normalized vector.
     * @throws IllegalStateException if this is a zero vector.
     */
    public Vector3D normalize(){

        if( this.getMagnitude() < 1e-10 ){
            throw new IllegalStateException ("Cannot normalize a zero magnitude vector");
        }

        double magnitude = this.getMagnitude();
        return new Vector3D(this.x/magnitude,this.y/magnitude,this.z/magnitude);
    }

    /**
     * Adds this vector to another vector and returns the resulting vector.
     * @param other The vector to add to this vector.
     * @return The resulting vector after addition.
     */
    public Vector3D add(Vector3D other){
        return new Vector3D(this.x+other.x,this.y+other.y,this.z+other.z);
    }

    /**
     * Multiplies this vector by a constant and returns the resulting vector.
     * @param c The constant to multiply the vector by.
     * @return The resulting vector after multiplication.
     */
    public Vector3D multiply(double c){
        return new Vector3D(this.x * c,this.y * c,this.z * c);
    }

    /**
     * Calculates the dot product of this vector with another vector.
     * @param other The vector to calculate the dot product with.
     * @return The dot product of this vector and the other vector.
     */
    public double dotProduct(Vector3D other){
        return this.x * other.x + this.y * other.y + this.z * other.z;
    }

    /**
     * Calculates the angle in degrees between this vector and another vector.
     * @param other The vector to calculate the angle with.
     * @return The angle in degrees between this vector and the other vector.
     * @throws IllegalStateException if either this or the other vector is a zero vector.
     */
    public double angleBetween(Vector3D other){
        if( this.getMagnitude() < 1e-10 || other.getMagnitude() < 1e-10){
            throw new IllegalStateException ("Cannot calculate the angle between zero vector");
        }
        return Math.toDegrees(Math.acos(this.dotProduct(other) / (this.getMagnitude() * other.getMagnitude())));
    }

    /**
     * Calculates the cross product of this vector with another vector.
     * @param other The vector to calculate the cross product with.
     * @return The resulting vector after the cross product.
     */
    public Vector3D crossProduct(Vector3D other){
        return new Vector3D(this.y * other.z - this.z * other.y,this.z * other.x - this.x * other.z,this.x * other.y - this.y * other.x);
    }

}