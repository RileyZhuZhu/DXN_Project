// Create a WorldWindow for the canvas.
var wwd = new WorldWind.WorldWindow("dbcanvasOne");

wwd.addLayer(new WorldWind.BMNGOneImageLayer());
// wwd.addLayer(new WorldWind.BMNGLandsatLayer());

wwd.addLayer(new WorldWind.CompassLayer());
wwd.addLayer(new WorldWind.CoordinatesDisplayLayer(wwd));
wwd.addLayer(new WorldWind.ViewControlsLayer(wwd));

var aa=new WorldWind.AtmosphereLayer();
aa.displayName="atmosphere";
wwd.addLayer(aa);

wwd.navigator.lookAtLocation={latitude:36,longitude:103.8}