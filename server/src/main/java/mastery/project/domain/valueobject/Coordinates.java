package mastery.project.domain.valueobject;

public record Coordinates(
     double x,
     double y
) {

    public double distanceTo(Coordinates other) {
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }
}
