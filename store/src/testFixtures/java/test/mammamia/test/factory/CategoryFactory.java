package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.entity.Category;
import org.mammamia.store.command.domain.repository.CategoryRepository;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.CategoryFixture;

@Component
@RequiredArgsConstructor
public class CategoryFactory {

    private final CategoryRepository categoryRepository;

    public Category get() {
        return categoryRepository.save(CategoryFixture.create());
    }
}
