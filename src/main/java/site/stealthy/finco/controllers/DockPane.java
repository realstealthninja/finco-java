package site.stealthy.finco.controllers;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseDragEvent;
import javafx.scene.input.MouseEvent;

public class DockPane extends VBox {
	private DockArea parentDock;
	private Point2D dragDelta = Point2D.ZERO;
	private Logger logger = LoggerFactory.getLogger(DockPane.class);
	
	public DockPane() {
		this.addEventHandler(MouseDragEvent.MOUSE_DRAGGED, (event) -> onMouseDragged(event));
		var hello = new BackgroundFill(Color.ALICEBLUE, null, null);
		this.setBackground(new Background(hello));
	}
	
	public void onMousePressed(MouseEvent event) {
		this.dragDelta = new Point2D((getTranslateX() + getLayoutX()) - event.getSceneX(), (getLayoutY() + getTranslateY()) - event.getSceneY());
	}
	
	public void onMouseDragged(MouseEvent event) {
		logger.info("x: {}, y: {}, event: ({},{})", getTranslateX(), getTranslateY(), event.getSceneX(), event.getSceneY());	

		setTranslateX(event.getSceneX() - dragDelta.getX() - getWidth() / 2.0);
		setTranslateY(event.getSceneY() - dragDelta.getY() + getHeight() / 2.0 );
	}

	public DockArea getParentDock() {
		return parentDock;
	}

	public void setParentDock(DockArea parentDock) {		
		if (this.parentDock != null) {
			this.parentDock.getChildren().remove(this);
		}
		
		this.parentDock = parentDock;
		this.parentDock.getChildren().add(this);
	}
	
}
