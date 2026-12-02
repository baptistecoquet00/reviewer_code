package fr.esgi.cleancode.reviewercode.user.adapters.in;

public record FixedCurrentUser(UserId userId) implements CurrentUserProvider {

    @Override
    public UserId currentUser() {
        return userId;
    }
}
