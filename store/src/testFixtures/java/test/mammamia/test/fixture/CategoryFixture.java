package test.mammamia.test.fixture;

import org.mammamia.store.command.domain.entity.Category;

import java.util.UUID;

public class CategoryFixture {

    public static Category create() {
        return Category.from(
          "Test-Category-" + UUID.randomUUID().toString().substring(0, 8)
        );
    }
}
