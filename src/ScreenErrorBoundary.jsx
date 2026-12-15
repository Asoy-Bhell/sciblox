import React from 'react';
import {t} from './i18n';

export default class ScreenErrorBoundary extends React.Component {
  state={error:null};
  static getDerivedStateFromError(error){return {error};}
  render(){
    if(!this.state.error)return this.props.children;
    return <section className="welcome screen-error" role="alert">
      <h2>{t('This screen needs to be reloaded.')}</h2>
      <p>{t('Your saved progress is safe. Return to the map and try again.')}</p>
      <button className="primary" onClick={()=>window.location.reload()}>{t('Reload screen')}</button>
    </section>;
  }
}
