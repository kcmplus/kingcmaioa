import type { ExtractPropTypes } from 'vue';

import { withInstall } from '@kingcmaioa/utils';

import Carousel from './src/Carousel.vue';
import { carouselProps } from './src/props';

export const KingcmaioaCarousel = withInstall(Carousel);
export declare type KingcmaioaCarouselProps = Partial<ExtractPropTypes<typeof carouselProps>>;
