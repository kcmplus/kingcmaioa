import { withInstall } from '@kingcmaioa/utils';

import UploadBtn from '../upload/src/UploadBtn.vue';
import ImageSelect from './src/ImageSelect/index.vue';
import UploadFile from './src/UploadFile.vue';
import UploadImg from './src/UploadImg.vue';
import UploadImgSingle from './src/UploadImgSingle.vue';

export const KingcmaioaUploadBtn = withInstall(UploadBtn);
export const KingcmaioaUploadFile = withInstall(UploadFile);
export const KingcmaioaUploadImg = withInstall(UploadImg);
export const KingcmaioaUploadImgSingle = withInstall(UploadImgSingle);
export const KingcmaioaImageSelect = withInstall(ImageSelect);

export { default as UploadFileItem } from './src/SimpleUploader/FileItem.vue';
