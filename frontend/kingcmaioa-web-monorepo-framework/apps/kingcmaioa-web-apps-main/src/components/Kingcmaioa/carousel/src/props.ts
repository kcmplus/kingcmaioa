export const carouselProps = {
  height: { default: 200, type: Number },
  imgList: { default: () => [], type: Array },
  autoplay: { default: true, type: Boolean },
  direction: { default: 'horizontal', type: String },
  interval: { default: 3000, type: Number },
  indicatorPosition: { default: 'bottomRight', type: String },
  arrow: { default: 'never', type: String },
  imageFillStyle: { default: 'cover', type: String },
  disabled: { default: false, type: Boolean },
};
