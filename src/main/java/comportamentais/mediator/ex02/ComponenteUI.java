package comportamentais.mediator.ex02;

public abstract class ComponenteUI {
    protected CheckoutMediator mediator;
    public ComponenteUI(CheckoutMediator mediator){
        this.mediator = mediator;
    }
}
