<template>
	<view :class="'kingcmaioa-button kingcmaioa-button-'+align">
		<u-button :custom-style="customStyle" :type="realType" :disabled="disabled"
			@click="onClick">{{buttonText}}</u-button>
	</view>
</template>
<script>
	export default {
		name: 'kingcmaioa-button',
		props: {
			align: {
				default: 'left'
			},
			buttonText: {
				default: ''
			},
			disabled: {
				type: Boolean,
				default: false
			},
			type: {
				default: ''
			}
		},
		computed: {
			realType() {
				return !this.type ? 'default' : this.type === 'danger' ? 'error' : this.type
			}
		},
		data() {
			return {
				customStyle: {
					display: 'inline-block'
				}
			}
		},
		methods: {
			onClick(event) {
				this.$emit('click', event)
			}
		}
	}
</script>
<style lang="scss" scoped>
	.kingcmaioa-button {
		width: 100%;

		&.kingcmaioa-button-left {
			text-align: left;
		}

		&.kingcmaioa-button-center {
			text-align: center;
		}

		&.kingcmaioa-button-right {
			text-align: right;
		}
	}
</style>
